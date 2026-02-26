# MICROSERVICIO DE ANTI FRAUDE

## Descripción

Este microservicio se encarga de revisar y validar las diferentes operaciones del banco (ejm: Transacciones financieras)

## Funcionamiento

Recupera los eventos de un tópico a través de un consumer para luego en la capa service evaluarlo usando las reglas de negocio, una vez evaluado se publica en otro tópico del cual el microservicio del proyecto owner de la operación lo obtendrá con el nuevo estado.

## Diagrama de componentes

Módulo Transaction

```mermaid
flowchart LR

%% ================================
%% EVENT STREAMING LAYER
%% ================================

subgraph Event_Streaming_Kafka_Cluster
    TC[TOPIC<br>transaction-created]
    TV[TOPIC<br>transaction-validated]
end

%% ================================
%% MICROSERVICE LAYER
%% ================================

subgraph Kubernetes_Cluster
    MS[MICROSERVICE<br>ms-antifraud<br>module: Transaction]
end

%% ================================
%% FLOW
%% ================================

MS -->|Consume| TC
MS -->|Publish Result| TV
```

## Levantar el proyecto localmente

1. Levantar kafka, esto ya está incluido en los pasos para levantar el proyecto ms-financial-transaction indicados del README
2. Levantar el proyecto localmente (Active profiles: local), tener instalado Java 25

## Levantar el proyecto usando docker (v0.0.2)

El objetivo de esta versión del proyecto es para que los usuarios técnicos que deseen utilizar el microservicio puedan levantar todos los recursos utilizando docker y probar el funcionamiento del microservicio.

IMPORTANTE: Ubícate en la ruta de la raíz del proyecto

1. Ejecutar los siguientes comandos para levantar cada servicio que son kafka y el microservicio de anti fraude. Además de crear los tópicos.

    ### Opción 1

    - Si el servicio ms-financial-transaction no levantó correctamente es probable que la causa sea porque un servicio anterior falló, debe de reintentar ejecutar el comando en unos 15 segundos aprox.

    ```bash
      $ docker compose up -d 
    ```

    ### Opción 2

    - Tener en cuenta al levantar el servicio ms-financial-transaction deben estar levantados todos los anteriores servicios. Esperar entre cada servicio unos 15 segundos aprox.

    ```bash
        $ docker compose up -d kafka
        $ docker compose up -d ms-antifraud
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

- KAFKA
   - Número de hilos para consumidores kafka: 3
      - Total de consumidores: 6 pods x 3 = 18 consumers
   - Cantidad de particiones: 18 (cada consumer podrá consumir de una partición sin bloquearse)
