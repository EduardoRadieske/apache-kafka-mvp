# 🐳 Hello World of Kafka with Zookeeper in Docker

This guide demonstrates the minimal setup and basic commands for running **Kafka** with **Zookeeper** using Docker.

---

## 🚀 Setup

1. Clone the repository:
   ```bash
   git clone https://github.com/confluentinc/cp-docker-images/tree/5.3.3-post
   ```

2. Start the Kafka cluster example:
   ```bash
   cd cp-docker-images/examples/kafka-cluster
   docker-compose up -d
   ```

---

## 📦 Topic Management

### Create a new topic
```bash
kafka-topics --create --bootstrap-server localhost:29092 --replication-factor 3 --partitions 3 --topic meutopico
```

### List all topics
```bash
kafka-topics --list --bootstrap-server localhost:29092
```

### Describe a topic
```bash
kafka-topics --describe --bootstrap-server localhost:29092 --topic meutopico
```

---

## 💬 MVP - Producer & Consumer

### Producer (send messages)
```bash
kafka-console-producer --broker-list localhost:29092 --topic meutopico
```

### Consumer (receive messages)
```bash
kafka-console-consumer --bootstrap-server localhost:29092 --topic meutopico
```

#### View from the beginning
```bash
kafka-console-consumer --bootstrap-server localhost:29092 --topic meutopico --from-beginning
```

#### Use a consumer group
```bash
kafka-console-consumer --bootstrap-server localhost:29092 --topic meutopico --from-beginning --group a
```

#### Describe consumer group
```bash
kafka-consumer-groups --group a --bootstrap-server localhost:29092 --describe
```

---

✅ **You now have a minimal Kafka setup running locally with Docker!**