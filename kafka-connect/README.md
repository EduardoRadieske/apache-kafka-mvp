# Apache Kafka with MySQL and Elasticsearch Sync

This MVP demonstrates the integration of **Apache Kafka**, **MySQL**, and **Elasticsearch** using **Kafka Connect** within a Docker environment.

## 🧩 Components
- **Apache Kafka**
- **Kafka Connect**
- **MySQL**
- **Elasticsearch**
- **Docker Compose**

---

## 🚀 How to Run

1. **Start the Docker environment**

   ```bash
   docker-compose -f kafkaconnect-mysql-elasticsearch/docker-compose.yaml up -d
   ```

2. **Create connector configuration files**

   - `es-sink.properties`  
   - `mysql.properties`

   Example structure:
   ```bash
   kafkaconnect-mysql-elasticsearch/
   ├── docker-compose.yaml
   └── connectors/
       ├── es-sink.properties
       └── mysql.properties
   ```

3. **Upload Connect configs**
   - Open **Confluent Control Center**.
   - Go to **Connect → Add connector**.
   - Upload the `.properties` files created earlier.

4. **Test the integration**
   - Perform **INSERT**, **UPDATE**, and **DELETE** operations in MySQL.
   - Verify that the changes are synced correctly to **Elasticsearch** through Kafka Connect.

---

## 📘 Notes
- Ensure all services are running before uploading connectors.
- Modify the connector properties according to your MySQL and Elasticsearch setup.

---