# 🧠 Apache Kafka Docker Examples

This repository contains minimal and practical **Kafka** setups using **Docker Compose**, covering basic usage and connector integrations.

---

## 📂 Projects

### 1. **Kafka Cluster (Hello World)**
Simple Kafka + Zookeeper environment with producer/consumer examples.

📁 Path: `kafka-cluster/`  
🧰 Includes:
- Topic creation commands  
- Producer & consumer examples  

---

### 2. **Kafka Connect with MySQL & Elasticsearch**
MVP integration using **Kafka Connect** to sync **MySQL** → **Elasticsearch** via topics.

📁 Path: `kafkaconnect-mysql-elasticsearch/`  
🧰 Includes:
- MySQL source connector  
- Elasticsearch sink connector  
- Docker Compose setup  

---

### 3. **Kafka with Spring Boot (Java 21)**
Study project using **Apache Kafka** with **Spring Boot (Java 21)**, containing **1 Producer** and **2 Consumers**.  
All services are containerized and executed via **Docker Compose**, each with its own **Dockerfile**.

📁 Path: `kafka-spring-boot/`  
🧰 Includes:
- 1 Producer app  
- 2 Consumer apps  
- Kafka broker  
- Docker Compose setup  

---

## 🚀 Requirements
- Docker & Docker Compose  
- Basic knowledge of Kafka commands  

---

## 🧩 Goal
Provide ready-to-run **Kafka Docker examples** for learning, testing, and quick integration demos.