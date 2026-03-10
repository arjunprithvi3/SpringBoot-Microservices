Kafka‑Based Order Processing Microservices

This project is a Spring Boot microservices system built using Apache Kafka to demonstrate event‑driven architecture and Spring Cloud principles.
The system exposes REST APIs to create orders, publishes order events to Kafka, and allows other services to consume events asynchronously, enabling loose coupling and scalability.

🔑 Key Components

Order Service:
Spring Boot REST API produces OrderEvent messages to Kafka
Generates UUID‑based order IDs

Base Domains:
Shared module containing DTOs and event models acts as a contract between producers and consumers ensures data consistency across services

Apache Kafka:
Asynchronous messaging,
Decouples microservices,
Supports scalable event processing

Spring Cloud (Conceptual Integration)

Service discovery,
Centralized configuration,
API Gateway,
Resilience and observability


✅ Architecture Style

Event‑Driven Microservices
Loose coupling via Kafka
Scalable and fault‑tolerant
Production‑oriented design

🛠️ Tech Stack

Java 17,
Spring Boot,
Spring Kafka,
Apache Kafka,
Spring Cloud,
Jackson,
Maven
