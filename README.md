# JobApplicationManager
This project is a Spring Boot–based backend service designed using event-driven architecture principles to handle job application submissions in a scalable and decoupled manner. The service exposes a REST API that accepts multipart form data, processes candidate applications, and securely uploads resume documents to MinIO object storage running via Docker. Each document is assigned a unique identifier to ensure traceability and consistency across downstream systems.

Upon successful file persistence, the application publishes a `DOCUMENT_UPLOADED` domain event to Apache Kafka using a dedicated producer configuration. The event contains structured metadata including document ID, storage bucket, object key, content type, and timestamp. Kafka is provisioned locally using Docker Compose, enabling asynchronous communication and loose coupling between services. This architecture supports future extensibility, allowing independent consumers such as metadata processors, validation services, or workflow engines to react to document events without impacting the core upload flow.

 Technology Highlights
- Spring Boot for RESTful API development
- Apache Kafka for asynchronous, event-driven communication
- MinIO (S3-compatible object storage) running in Docker
- Explicit Kafka producer configuration for reliability and clarity
- Docker & Docker Compose for local infrastructure orchestration
- JSON-based event payloads with schema-ready design
