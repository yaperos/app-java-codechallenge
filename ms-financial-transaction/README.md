# MICROSERVICIO DE TRANSACCIONES FINANCIERAS

## Descripción

Este microservicio se encarga de guardar una nueva transacción en la base de datos y enviarlo a que sea evaluado por el microservicio de anti-fraude. Además también brinda el servicio de recuperar de una transacción guardada en la base de datos.

## Funcionamiento

Recibe las nuevas transacciones, después las guarda en la base de datos con el estado PENDING, y luego se publica la información de la transacción para que sea evaluada en el tópico, finalmente a través de un consumer obtendrá el evento de un tópico con la información de la transacción evaluada, y guarda el nuevo estado en la base de datos.
También brinda las transacciones que fueron almacenados en la base de datos, en caso que se consulte más de una vez la misma información, se retornará la respuesta almacenada en caché Redis, esta información dura 1 minuto en la caché.

## Diagrama de componentes

### Guardar Transacciones financieras

```mermaid
flowchart LR

%% ================================
%% MICROSERVICE LAYER
%% ================================

subgraph Kubernetes_Cluster
    MS[MICROSERVICE<br>ms-financial-transaction]
end

%% ================================
%% EVENT STREAMING LAYER
%% ================================

subgraph Event_Streaming_Kafka_Cluster
    TC[TOPIC<br>transaction-created]
    TV[TOPIC<br>transaction-validated]
end

%% ================================
%% DATABASE LAYER
%% ================================

subgraph Database
    DB[DATABASE<br>yape_db]
end

%% ================================
%% FLOW
%% ================================

MS -->|Store| DB
MS -->|Publish| TC
MS -->|Consume| TV
MS -->|Update status| DB
```

### Recuperar una transacción financiera

```mermaid
flowchart LR

%% ================================
%% MICROSERVICE LAYER
%% ================================

subgraph Kubernetes_Cluster
    MS[MICROSERVICE<br>ms-financial-transaction]
end

%% ================================
%% DATABASE LAYER
%% ================================

subgraph Database
    DB[DATABASE<br>yape_db]
end

%% ================================
%% REDIS LAYER
%% ================================

subgraph Redis
    RD[REDIS<br>data_yape_cache]
end

%% ================================
%% FLOW
%% ================================

MS -->|Retrieve| DB
MS -->|Store| RD
```

## Levantar el proyecto localmente (v0.0.1)

El objetivo de esta versión del proyecto es para que los desarrolladores tengan un proyecto listo y funcional para que puedan añadir nuevas funcionalidades y probarlo.

IMPORTANTE: Ubícate en la ruta de la raíz del proyecto

1. Ejecutar los siguientes comandos para levantar la base de datos postgres y kafka.

    ```bash
    $ docker compose -f .\devops\docker-compose.yml up -d
    $ docker exec -it kafka_server bash
    $ kafka-topics --bootstrap-server localhost:9092 --create --topic transaction-created --partitions 1 --replication-factor 1
    $ kafka-topics --bootstrap-server localhost:9092 --create --topic transaction-validated --partitions 1 --replication-factor 1
    ```

2. Levantar localmente Redis
3. Levantar el proyecto localmente (Active profiles: local), tener instalado Java 25

## Levantar el proyecto usando docker (v0.0.2)

El objetivo de esta versión del proyecto es para que los usuarios técnicos que deseen utilizar el microservicio puedan levantar todos los recursos utilizando docker y probar el funcionamiento del microservicio.

IMPORTANTE: Ubícate en la ruta de la raíz del proyecto

1. Ejecutar los siguientes comandos para levantar cada servicio que son la base de datos postgres, kafka, redis, y finalmente el microservicio de transacciones financieras. Además de crear los tópicos.

   ### Opción 1
   
   - Si el servicio ms-financial-transaction no levantó correctamente es probable que la causa sea porque un servicio anterior falló, debe de reintentar ejecutar el comando en unos 15 segundos aprox.
   
   ```bash
      $ docker compose up -d
   ```
   
   ### Opción 2
   
   - Tener en cuenta al levantar el servicio ms-financial-transaction deben estar levantados todos los anteriores servicios. Esperar entre cada servicio unos 15 segundos aprox.
   
   ```bash
      $ docker compose up -d postgres
      $ docker compose up -d zookeeper
      $ docker compose up -d redis
      $ docker compose up -d kafka
      $ docker compose up -d ms-financial-transaction
   ```
   
   ### Crear Tópicos
   
   ```bash
      $ docker exec -it kafka_server bash
      $ kafka-topics --bootstrap-server localhost:9092 --create --topic transaction-created --partitions 1 --replication-factor 1
      $ kafka-topics --bootstrap-server localhost:9092 --create --topic transaction-validated --partitions 1 --replication-factor 1
   ```

## Valores a si deseas utilizarlo o probar localmente

- Active profiles: local
- Version 0.0.1: levantar local
- Version 0.0.2: levantar el contenedor

## Valores a usar para la alta transaccionalidad (Utilizar Active Profiles: dev para apuntar a estos valores)

TPS: 8000

Se realizan pruebas de performance utilizando JMeter, de donde obtenemos una configuración recomendable.

### En Kubernetes

   - BASE DE DATOS
     - Mínima cantidad de pods (minReplicas): 4
     - Máxima cantidad de pods (maxReplicas): 6
     - Máxima cantidad de pools de la DB por pod: 50 (Total de conexiones: 6 pods x 50 conexiones = 300 conexiones) Tener en cuenta que la base de datos adquirida tenga una cantidad de conexiones por encima de los 350 (SHOW max_connections) PostgreSQL con más de 16 cores
   - REDIS
     - TTL Redis: 180 segundos
     - Data REDIS: 4GB RAM separado para REDIS
       - activa: TPS x TTL = 8000 x 180 = 1,440,000 keys activas
       - Memoria REDIS = Claves x Tamaño (2KB aprox) = 2,8880,000 KB = 2.8GB
       - Agregando Overhead (30%): 3.6 a 4GB 
     - Estrategia de optimización de memoria en Redis: maxmemory-policy = allkeys-lru
   - KAFKA
     - Número de hilos para consumidores kafka: 3
       - Total de consumidores: 6 pods x 3 = 18 consumers
     - Cantidad de particiones: 18 (cada consumer podrá consumir de una partición sin bloquearse)
