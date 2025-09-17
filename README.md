# Logs Processing System with Kafka & Spring Boot

## 📌 Project Overview
This project demonstrates a **distributed log processing system** using **Apache Kafka** and **Spring Boot**.  
It simulates log events produced by different services (login, comments, payment and support) publishes them to a Kafka 
topic, consumes and processes them in real-time, and exposes aggregated **metrics via a REST API**.

The main idea is to showcase how a Kafka-based architecture can be used for:
- Real-time log ingestion
- Stream processing and metrics calculation
- Exposing processed insights via a RESTful API

---

## 🛠️ Technologies Used
- **Java 17**
- **Spring Boot 3** (Web, Kafka, Scheduling)
- **Apache Kafka**
- **ZooKeeper** (for Kafka broker coordination)
- **Docker & Docker Compose** (for container orchestration)
- **Maven** (for build and dependency management)

---

## 🚀 How to Run the Project

### 1. Clone the repository
```bash
git clone https://github.com/marcosmatasousa/logs-project.git
cd logs-project
```

### 2. Build the applications

Make sure you have Maven installed locally.
Inside each application folder (log-producer and metrics-service):
```bash
mvn clean package -DskipTests
```

### 3. Start the system with Docker Compose
```bash
docker-compose up --build
```

To stop the execution, I recommend to run:
```bash
docker-compose down -v
```

## 📡 API Endpoints
### Base URL
This will show metrics for all the services
```bash
http://localhost:8081/metrics
```

For example:
```bash
GET /metrics
```

Response example:
```bash
{
  "comments": {
    "service": "comments",
    "totalLogs": 2,
    "successCount": 1,
    "errorCount": 1,
    "successRate": 50,
    "errorRate": 50,
    "warningRate": 0,
    "avgLatency": 3635.5,
    "minLatency": 866,
    "maxLatency": 6405,
    "lastUpdate": 1758132402088
  },
  "payment": {
    "service": "payment",
    "totalLogs": 1,
    "successCount": 1,
    "errorCount": 0,
    "successRate": 100,
    "errorRate": 0,
    "warningRate": 0,
    "avgLatency": 2971,
    "minLatency": 2971,
    "maxLatency": 2971,
    "lastUpdate": 1758132400089
  },
```

To get metrics for a specific service:
```bash
GET /metrics/{service}
```

There are four services available:
* login
* comments
* support
* payment

For example:

```bash
GET /metrics/login
```

Response:
```bash
{
  "service": "login",
  "totalLogs": 74,
  "successCount": 22,
  "errorCount": 30,
  "successRate": 29.7297297297297,
  "errorRate": 40.5405405405405,
  "warningRate": 29.7297297297297,
  "avgLatency": 6767.28378378378,
  "minLatency": 262,
  "maxLatency": 14712,
  "lastUpdate": 1758132685076
}
```

## 📊 System Architecture
``` bash
+-------------------+       +-------------------+       +-------------------+
|   Log Producer    | --->  |    Kafka Broker   | --->  |  Metrics Service  |
| (Spring Boot app) |       |   Topic: logs.raw |       |   REST API @8081  |
+-------------------+       +-------------------+       +-------------------+
```

* Log Producer generates random log events every few seconds and publishes them to logs.raw

* Metrics Service consumes these events, aggregates metrics per service, and exposes them via REST.

* Kafka ensures decoupled, scalable communication between producer and consumer.


