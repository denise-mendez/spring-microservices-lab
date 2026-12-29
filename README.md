# spring-microservices-lab

A hands-on portfolio repository for practicing modern Java, Spring Boot, microservices, cloud-native development, security, observability, and deployment concepts.

The repository is organized as a series of labs. Each one focuses on a specific concept and contains its own application and configuration.

## Objectives

The goals of this repository are to:

- Build practical experience with Spring Boot and microservices
- Practice clean REST API design
- Apply layered application architecture
- Implement authentication and authorization
- Document APIs using OpenAPI
- Containerize applications with Docker
- Work with cloud services
- Explore service discovery and centralized configuration
- Implement API gateways
- Add request tracing and correlation IDs
- Deploy applications to Kubernetes
- Practice Kubernetes scaling and rolling updates
- Apply automated testing at different application layers
- Maintain clean Git history and technical documentation


## Technologies

Technologies explored throughout the labs include:

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- JWT
- OAuth 2.0
- OpenAPI
- Maven
- JUnit
- Mockito
- MockMvc
- H2
- Docker
- Docker Compose
- AWS
- Netflix Eureka
- Spring Cloud Config
- Spring Cloud Gateway
- RestClient
- Spring Cloud Load Balancer
- Spring WebFlux
- Apache Kafka
- Kubernetes

The exact technologies depend on the scope of each lab.

## Repository Structure

```text
spring-microservices-lab/
│
├── 01-rest-api-jpa/
├── 02-jwt-security/
├── 03-oauth2-resource-server/
├── 04-openapi/
├── 05-microservices-split/
├── 06-docker-compose/
├── 07-s3-file-storage/
├── 08-config-server/
├── 09-eureka-discovery/
├── 10-syncrhonous-service-communication/
├── 11-api-gateway/
├── 12-correlation-id/
├── 13-kafka-messaging/
├── 14-resilience
├── 15-rate-limit
├── 16-kubernetes-deployment/
├── 17-kubernetes-scaling/
└── 18-rolling-update/
```

Each lab is designed as an independent exercise focused on a particular concept.

## Lab Roadmap

### 01 - REST API with JPA

**Status:** Implemented

Focus:

- RESTful API design
- Spring MVC
- Layered architecture
- DTOs
- Request validation
- Spring Data JPA
- H2
- Derived repository queries
- Global exception handling
- HTTP status codes
- JUnit
- Mockito
- MockMvc
- JPA testing

Implemented operations:

```text
POST   /api/stories
GET    /api/stories
GET    /api/stories/{id}
GET    /api/stories?status=?
PUT    /api/stories/{id}
DELETE /api/stories/{id}
```

# 02 - JWT Security

**Status:** Implemented

This lab extends the Story REST API from `01-rest-api-jpa` by adding stateless authentication and authorization with Spring Security and JWT.

The main security flow is:

```text
Client
   │
   │ username + password
   ▼
AuthenticationManager
   │
   ▼
JWT
   │
   │ Authorization: Bearer <JWT>
   ▼
JwtAuthenticationFilter
   │
   ▼
SecurityContext
   │
   ▼
Role Authorization
   │
   ▼
Story Ownership / Visibility
```

## Focus

### Authentication

- User registration
- BCrypt password encoding
- Username/password authentication
- JWT generation
- JWT signature and expiration validation
- Bearer token authentication
- Stateless session configuration
- JWT authentication filter
- Spring Security `SecurityContext`

Authentication endpoints:

```text
POST /api/auth/register
POST /api/auth/login
```

Public registration automatically creates a:

```text
USER
```

The client cannot self-assign `AUTHOR` or `ADMIN`.

### Authorization

Three roles are supported:

- `USER` can consume published content.
- `AUTHOR` can create Stories and manage their own Stories.
- `ADMIN` can manage any Story.

### Story Ownership

Every Story belongs to an author.

```text
Story
└── author → User
```

The author is derived from the authenticated user rather than accepted from the request.

This prevents a client from creating a Story on behalf of another user.

### Story Visibility

Published Stories are public.

Draft Stories are protected based on role and ownership.

## Visibility Matrix

```text
                              Anonymous   USER   AUTHOR   ADMIN

Published Story                  Yes       Yes     Yes      Yes

Own Draft                        N/A       No      Yes      Yes

Another Author's Draft           No        No      No       Yes
```

## Write Authorization Matrix

```text
                              Anonymous   USER   AUTHOR   ADMIN

POST Story                       No        No      Yes     Yes

PUT own Story                    No        No      Yes     Yes

PUT another Author's Story       No        No      No      Yes

DELETE own Story                 No        No      Yes     Yes

DELETE another Author's Story    No        No      No      Yes
```

## JWT Configuration

JWT configuration is externalized:

```properties
security.jwt.secret=${JWT_SECRET}
security.jwt.expiration=3600000
```

The actual signing secret is provided through the runtime environment and is not committed to Git.

### 03 - Oauth2 Resource Server

**Status:** Backlog / Optional

Explore externally issued JWT validation using Spring Security OAuth2 Resource Server and an external identity provider.


## 04 - Open API

**Status:** Implemented

This lab extends the secured Story API by adding an explicit OpenAPI contract and interactive Swagger documentation.

The generated contract describes:

```text
Endpoints
+
Request Schemas
+
Response Schemas
+
HTTP Status Codes
+
Error Responses
+
JWT Bearer Authentication
```

#### Focus

- Springdoc OpenAPI integration
- Swagger UI
- API metadata
- Authentication endpoint documentation
- Story endpoint documentation
- Request/response schemas
- Error response schemas
- HTTP response codes
- JWT Bearer security scheme
- Protected endpoint security requirements

_**Documentation Endpoints**_
```text
GET /v3/api-docs
GET /v3/api-docs.yaml
GET /swagger-ui.html
```

#### Documented API

_**Authentication**_

```text
POST /api/auth/register
POST /api/auth/login
```

_**Stories**_

```text
POST   /api/stories
GET    /api/stories
GET    /api/stories/{id}
GET    /api/stories?status=PUBLISHED
GET    /api/stories?status=DRAFT
PUT    /api/stories/{id}
DELETE /api/stories/{id}
```

_**Security**_

The OpenAPI specification defines JWT Bearer authentication:

```text
type   = http
scheme = bearer
format = JWT
```

Public operations:

```text
POST /api/auth/register
POST /api/auth/login
GET  /api/stories/**
```

Protected operations:

```text
POST   /api/stories
PUT    /api/stories/{id}
DELETE /api/stories/{id}
```

Protected operations reference:

```text
bearerAuth
```

#### Response Documentation

The API documents relevant responses including:

```text
200 OK
201 Created
204 No Content
400 Bad Request
401 Unauthorized
403 Forbidden
404 Not Found
409 Conflict
```

Application errors use the existing `ErrorResponse` model:

```json
{
  "status": 404,
  "error": "STORY_NOT_FOUND",
  "message": "Story with id 999 was not found"
}
```



#### Main Learning Outcome

This lab evolves the Story API from:

```text
Working REST API
```

into:

```text
Working REST API
       +
Machine-readable OpenAPI contract
       +
Interactive Swagger documentation
```


# 05 - Microservices Split

This lab decomposes the Story application into independently deployable Spring Boot services while preserving the authentication, authorization, ownership, and API behavior implemented in previous labs.

## Key Takeaway
Each service is now an independent Spring Boot application with its own:

- Maven build
- Application configuration
- Persistence boundary
- API contract
- OpenAPI/Swagger documentation

## Services

### Auth Service

```text
Port: 8081
```

Responsibilities:

- Account registration
- Password encoding with BCrypt
- Credential authentication
- Role management
- JWT generation
- Identity propagation

Additional endpoints: (To augment functionality)

```text
PATCH /api/auth/accounts/{id}/role
```

### User Service

```text
Port: 8082
```

Responsibilities:

- User domain ownership
- User persistence (To be implemented)
- User retrieval (To be implemented)

### Story Service

```text
Port: 8083
```

Responsibilities:

- Story creation
- Story retrieval
- Story updates and deletion
- Published/Draft visibility
- Story ownership
- Role-based authorization


## Main Learning Outcome

Cross-service relationships are represented through identifiers and authenticated claims rather than shared JPA entities.

### 06 - Docker Compose

**Status:** Backlog

Reason: local resource constrains.

### 07 - S3 File Storage

**Status:** Backlog / Optional

AWS integration for external file storage


### 08 - Config Server

**Status:** Implemented

This lab introduces centralized configuration management for the Story microservices using Spring Cloud Config.

The Auth, User, and Story services retrieve their environment-specific configuration from a Config Server instead of keeping all configuration locally.

## Architecture

```text
story-lab-config-repo
        │
        │ Git
        ▼
config-server
    :8888
        │
        ├── auth-service  :8081
        ├── user-service  :8082
        └── story-service :8083
```

## External Configuration Repository

Configuration is stored in a separate Git repository:

```text
story-lab-config-repo/
├── application.properties
├── auth-service.properties
├── user-service.properties
└── story-service.properties
```

`application.properties` contains configuration shared across services.
`auth-service.properties`, `user-service.properties` and `story-service.properties` contain service-specific configuration such as:

```text
server port
datasource configuration
Hibernate configuration
JWT
```

## Config Client

Each microservice keeps only the configuration required to identify itself and locate Config Server.

## Configuration Loading Flow

```text
Microservice starts
       ↓
spring.application.name
       ↓
Config Server :8888
       ↓
Git configuration repository
       ↓
application.properties
       +
<service-name>.properties
       ↓
Spring Environment
       ↓
Application starts
```

## Config Server Endpoints

Configuration can be verified directly through:

```text
GET http://localhost:8888/auth-service/default

GET http://localhost:8888/user-service/default

GET http://localhost:8888/story-service/default
```

Each response exposes the property sources resolved for that application and profile.

## Startup Order

Config Server must be available before starting clients because the services use:

```properties
spring.config.import=configserver:[GitHub_Repository]
```

Recommended startup order:

```text
1. config-server

2. auth-service
3. user-service
4. story-service
```

The existing API behavior remains unchanged.
## Key Learning Outcome

Before this lab:

```text
auth-service
└── application.properties

user-service
└── application.properties

story-service
└── application.properties
```

After this lab:

```text
                    story-lab-config-repo
                          │
                          ▼
                    config-server
                          │
              ┌───────────┼───────────┐
              ▼           ▼           ▼
            Auth         User        Story
```


### 11 - Eureka Service Discovery

**Status:** Implemented

This lab introduces service registration and discovery using Spring Cloud Netflix Eureka.

The Auth, User, and Story microservices register themselves with a standalone Eureka Server, providing a centralized registry of available services.

Eureka Server is implemented as an independent Spring Boot application and it runs on:

```text
http://localhost:8761
```

## Standalone Configuration

This lab uses a single standalone Eureka Server.

```properties
server.port=8761

eureka.client.register-with-eureka=false
eureka.client.fetch-registry=false

eureka.server.enable-self-preservation=true
```

Because the registry is running as a standalone instance, it does not register itself with another Eureka Server and does not fetch a peer registry.

## Centralized Configuration

Eureka configuration is externalized through Spring Cloud Config.

The local Eureka configuration only contains the properties required to identify the application and locate Config Server:

```properties
spring.application.name=eureka-server

spring.config.import=configserver:http://localhost:8888
```

The operational configuration is stored in the external `story-lab-config-repo`:

```text
story-config-repo/
├── application.properties
├── eureka-server.properties
```

```properties
# eureka-server.properties

server.port=8761

eureka.client.register-with-eureka=false
eureka.client.fetch-registry=false

eureka.server.enable-self-preservation=true
```

## Eureka Clients

The following services register with Eureka:

```text
AUTH-SERVICE
USER-SERVICE
STORY-SERVICE
```


Their service discovery configuration includes:

```properties
eureka.client.service-url.defaultZone=http://localhost:8761/eureka/

eureka.client.register-with-eureka=true
eureka.client.fetch-registry=true
```

## Self-Preservation

Eureka self-preservation remains enabled:

```properties
eureka.server.enable-self-preservation=true
```

If Eureka detects an abnormal drop in service heartbeats, it can temporarily preserve existing registrations rather than immediately evicting large numbers of instances.

## Startup Order and Verification

The implementation was verified by:

- Starting Config Server
- Starting standalone Eureka Server
- Confirming the Eureka dashboard is available
- Starting Auth Service and verifying registration
- Starting User Service and verifying registration
- Starting Story Service and verifying registration
- Confirming all three services appear in Eureka
- Verifying existing REST and JWT behavior remains unchanged


## Key Learning Outcome

Before Eureka:

```text
Services identified by fixed host and port

Auth  → localhost:8081
User  → localhost:8082
Story → localhost:8083
```

After Eureka:

```text
Services register themselves

        ↓

Eureka Registry

        ↓

AUTH-SERVICE
USER-SERVICE
STORY-SERVICE
```

### 10 - Synchronous Service Communication

**Status:** Implemented

This lab introduces synchronous communication between the Story microservices using Spring `RestClient`, 
Eureka service discovery, and Spring Cloud LoadBalancer. This allows services to communicate using logical service names.

## Flow 1: Auth Service → User Service

When an account is registered:

```text
Client
   ↓
POST /api/auth/register
   ↓
Auth Service
   ↓
Create Account
   ↓
Account.id generated
   ↓
UserClient
   ↓
RestClient
   ↓
Spring Cloud LoadBalancer
   ↓
Eureka
   ↓
USER-SERVICE
   ↓
POST /internal/users
   ↓
Create User profile
```

The provisioning request contains only:

```json
{
  "accountId": 15,
  "username": "denise"
}
```

## Service Discovery

Callers use the logical service name:

```text
http://user-service
```

The resolution flow is:

```text
RestClient
    ↓
http://user-service
    ↓
Spring Cloud LoadBalancer
    ↓
DiscoveryClient
    ↓
Eureka
    ↓
available USER-SERVICE instances
    ↓
selected instance
```

This removes the caller's dependency on User Service's physical host and port.


## Flow 2: Story Service → User Service

When Story needs author information:

```text
Story
   ↓
authorId
   ↓
UserClient
   ↓
RestClient
   ↓
LoadBalancer
   ↓
Eureka
   ↓
USER-SERVICE
   ↓
GET /api/users/accounts/{accountId}
```

User Service returns its User representation, while Story Service consumes only the fields it needs.

```java
public record AuthorSummary(
        Long accountId,
        String username
) {
}
```

 Then story details response can enrich Story information with author data:

```json
{
  "id": 8,
  "title": "An special day",
  "status": "PUBLISHED",
  "author": {
    "accountId": 15,
    "username": "John Doe"
  }
}
```

The sequence is:

```text
Story Repository
      ↓
Story
      ↓
authorId
      ↓
USER-SERVICE
      ↓
AuthorSummary
      ↓
StoryDetailsResponse
```

Existing Story visibility rules are evaluated before retrieving author details.


## Key Learning Outcome

Services do not import each other's:

```text
Entities
Repositories
Services
DTO JARs
```

This lab also exposes an important trade-off of synchronous microservice communication:

```text
Immediate response and consistency
             vs
Availability coupling and partial failure
```

Communication happens through HTTP contracts. Small consumer DTOs are intentionally defined locally to avoid compile-time coupling between independently deployable applications.



### 11 - API Gateway

**Status:** Implemented

This lab introduces an API Gateway as the single entry point to the Story microservices.

Clients no longer need to know where Auth, User, and Story are running. Requests enter through the Gateway, which routes them to services registered with Eureka.

#### Supporting infrastructure:

```text
story-config-repo
        │
        ▼
Config Server :8888
        │
        ├── Eureka Server :8761
        ├── API Gateway   :8080
        ├── Auth Service  :8081
        ├── User Service  :8082
        └── Story Service :8083
```

#### Discovery-Based Routing

Routes target Eureka service IDs instead of physical host and port combinations:

```text
/api/auth/**
/api/accounts/**
        ↓
AUTH-SERVICE


/api/users/**
        ↓
USER-SERVICE


/api/stories/**
        ↓
STORY-SERVICE
```

The routing flow is:

```text
Client request
      ↓
API Gateway
      ↓
Path predicate
      ↓
logical service ID
      ↓
Eureka Server
      ↓
available instances
      ↓
Spring Cloud LoadBalancer
      ↓
selected service instance
```

#### Gateway Configuration

Gateway configuration is externalized through `story-config-repo`.

The Gateway keeps only its bootstrap configuration locally:

```properties
spring.application.name=api-gateway
spring.config.import=configserver:http://localhost:8888
```

The route configuration lives in:

```text
story-config-repo/api-gateway.properties
```

#### Existing Inter-Service Communication

The Gateway does not replace the synchronous communication implemented in the previous lab.

Two different communication paths now exist:

```text
External traffic

Client
   ↓
Gateway
   ↓
Auth / User / Story
```

and:

```text
Internal traffic

Auth / Story
     ↓
RestClient
     ↓
Eureka + LoadBalancer
     ↓
User Service
```

The Gateway solves how clients enter the system, while RestClient solves direct communication between services.

## Security

The Gateway currently acts as a routing layer.

JWT authentication and authorization remain enforced by the services that own the protected resources.

For example:

```text
Client
   ↓
Authorization: Bearer <JWT>
   ↓
Gateway
   ↓
Story Service
   ↓
JWT validation
   ↓
role and ownership checks
```

This preserves the existing authorization model.

#### Running the System

Recommended startup order:

```text
1. Config Server   :8888
2. Eureka Server   :8761
3. User Service    :8082
4. Auth Service    :8081
5. Story Service   :8083
6. API Gateway     :8080
```

The Eureka dashboard should contain:

```text
API-GATEWAY
AUTH-SERVICE
USER-SERVICE
STORY-SERVICE
```

## Verification

Existing integration scenarios were repeated through the Gateway instead of calling individual service ports. 
Functionality remains the same.


## Key Learning Outcome

The application evolved from multiple externally visible service addresses:

```text
Client
├── Auth :8081
├── User :8082
└── Story :8083
```

to a single entry point:

```text
Client
   ↓
API Gateway :8080
   ↓
Eureka
   ↓
LoadBalancer
   ↓
target service
```

This creates a clear boundary between external traffic and the internal traffic.


### 12 - Correlation id

**Status:** In Progress

## Focus

Add request correlation across the distributed application so a single operation can be followed through multiple services using the same identifier.

The correlationid contract is:

```text
HTTP header:
X-Correlation-Id

Logging context:
correlationId
```

The implementation supports both client-provided correlation IDs and automatically generated UUIDs.

## What Was Implemented

### Gateway correlation ID generation

The API Gateway is the normal entry point for external requests.

Its correlation filter:

- Reads `X-Correlation-Id` when supplied by the client
- Generates a UUID when the header is missing or blank
- Adds the correlation ID to the downstream request
- Returns the same value in the response header
- Stores the value in the reactive request context


### Shared correlation library

A reusable library was introduced:

```text
libs/
└── correlationid-common/
    ├── CorrelationIdConstants
    ├── CorrelationIdFilter
    └── CorrelationIdInterceptor
```

The library contains correlation infrastructure shared by the MVC services.

### MVC request filter

Auth, User, and Story use the shared `CorrelationIdFilter`, implemented with `OncePerRequestFilter`.

For every incoming request it:

```text
reads X-Correlation-Id
        ↓
generates fallback UUID if necessary
        ↓
stores correlationId in MDC
        ↓
executes request
        ↓
cleans MDC
```

The fallback UUID allows each service to remain independently usable even if it is called directly instead of through the Gateway.

### MDC logging context

The HTTP correlation ID is mapped to:

```text
correlationId
```

inside MDC.

This allows normal application logs to include the identifier without passing it through controller and service method parameters.

For example:

```text
[register-001] Registering account for username denise

[register-001] Creating user profile for account 1
```

The MDC value is removed after each request to prevent context from leaking between reused servlet threads.

### RestClient propagation

Auth and Story already perform synchronous service-to-service communication with User Service.

The shared `CorrelationIdInterceptor` reads the current correlation ID from MDC and adds it to outgoing `RestClient` requests:

```text
MDC
 correlationId=abc-123
        ↓
RestClient interceptor
        ↓
X-Correlation-Id: abc-123
        ↓
USER-SERVICE
```

This keeps the same identifier across service boundaries.

### Shared logging configuration

The console logging pattern was configured centrally so services can display the MDC correlation ID automatically.

Conceptually:

```text
timestamp
level
correlation ID
thread
logger
message
```

A missing value can be displayed explicitly as:

```text
NO-CORRELATION-ID
```

which helps identify requests that are not passing through the expected correlationid flow.

## Verification

The implementation was tested with both generated and client-provided correlation IDs.

### Generated ID

Request:

```text
GET /api/stories
```

without `X-Correlation-Id`.

Expected:

```text
Gateway generates UUID
        ↓
Story receives same UUID
        ↓
response includes X-Correlation-Id
```

### Client-provided ID

Request:

```text
X-Correlation-Id: manual-test-001
```

Expected:

```text
Gateway preserves manual-test-001
        ↓
downstream service receives manual-test-001
        ↓
response returns manual-test-001
```

## Key Learnings

### Correlation and logging are separate concerns

`X-Correlation-Id` transports the identifier between applications.

MDC makes that identifier available to logs inside MVC services.

```text
X-Correlation-Id
→ distributed HTTP context

correlationId
→ application logging context
```

### The Gateway and MVC services require different mechanisms

The Gateway uses reactive request processing, while Auth, User, and Story use the traditional Spring MVC/Servlet model.

Therefore, correlation handling uses:

```text
Gateway
→ GlobalFilter
→ reactive request context

Auth / User / Story
→ OncePerRequestFilter
→ MDC
```

The correlation contract remains the same even though the implementations differ.

### 13 - Event-Driven Communication with Apache Kafka

**Status:** Implemented 
Pending New comments and replies

## Focus

Implement asynchronous communication between microservices using Apache Kafka.

This lab introduces event-driven notifications, allowing Interaction Service to publish Story Like events and Notification Service to process them independently.

## What Was Implemented

### Kafka Producer
- Integrated Kafka into Interaction Service.
- Introduced `StoryLikedEvent` as the event contract.
- Published events after successful database transaction commits.
- Configured JSON serialization for Kafka messages.

### Kafka Consumer
- Implemented `StoryLikedEventConsumer` in Notification Service.
- Configured consumer groups and JSON deserialization.
- Added event processing through NotificationService.
- Implemented self-Like notification filtering.

### Notification Delivery
- Integrated User Service contact lookup using RestClient.
- Introduced an EmailSender abstraction.
- Implemented SMTP email delivery.
- Externalized email configuration and credentials.

### Correlation ID Propagation
- Included correlation IDs in Kafka events.
- Restored correlation IDs into MDC during event processing.
- Reused constants from the shared correlation ID library.
- Preserved correlation context for downstream HTTP requests.

## Key Learnings

- Kafka enables asynchronous communication between independently deployed services.
- Event-driven architecture reduces direct coupling between microservices.
- Publishing events after transaction commits prevents notifications for rolled-back operations.
- Producers and consumers must share compatible event contracts.
- Consumer groups manage message distribution and offset tracking.
- JSON serialization and deserialization require consistent configuration.
- MDC is thread-local and must be explicitly restored when consuming Kafka events.
- Microservices should communicate through APIs rather than accessing each other's databases.
- Email delivery requires proper configuration, error handling, and secure credential management.
- Kafka processing requires additional resilience mechanisms to handle failures and duplicate deliveries.

## Next Steps

- Implement Kafka retries and backoff.
- Configure Dead Letter Topics.
- Introduce notification delivery tracking.
- Implement idempotent consumers.

