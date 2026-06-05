# Katalon REST API and Kafka Consumer Testing

## Overview

This project is created as a technical assessment for API and Kafka testing using **Katalon Studio**.

The project covers:

1. RESTful API testing where Katalon acts as both:

   * API Consumer
   * API Producer

2. Kafka testing where Katalon acts as:

   * Kafka Consumer

The REST API test uses **JSONPlaceholder** as a public REST API provider.
The Kafka consumer test uses **Aiven Managed Kafka** because local Docker installation is restricted on the testing machine.

---

## Tech Stack

| Tool / Technology    | Purpose                                                       |
| -------------------- | ------------------------------------------------------------- |
| Katalon Studio       | Main automation testing tool                                  |
| Groovy               | Scripting language for Katalon test cases and custom keywords |
| JSONPlaceholder      | Public REST API provider                                      |
| Apache Kafka         | Message broker for Kafka testing                              |
| Aiven Managed Kafka  | Cloud-based Kafka broker                                      |
| Kafka Client Library | Java Kafka client dependency for consuming Kafka messages     |
| GitHub / GitLab      | Public repository for project submission                      |

---

## Project Structure

```text
restful-api-testing/
│
├── Object Repository/
│   ├── GET_Post_By_ID
│   ├── POST_Create_Post
│   ├── PUT_Update_Post
│   └── DELETE_Post
│
├── Test Cases/
│   ├── TC_GET_POST
│   ├── TC_CREATE_POST
│   ├── TC_UPDATE_POST
│   ├── TC_DELETE_POST
│   └── TC_KAFKA_CONSUMER
│
├── Test Suites/
│   └── TS_REST_API_AND_KAFKA_CONSUMER
│
├── Keywords/
│   └── kafka/
│       └── KafkaCloudConsumerKeyword.groovy
│
├── Include/
│   └── certs/
│       └── ca.pem
│
├── Profiles/
│   └── default
│
├── build.gradle
├── console.properties
├── .gitignore
└── README.md
```

---

## REST API Testing

### API Provider

This project uses **JSONPlaceholder** as the REST API provider.

Base URL:

```text
https://jsonplaceholder.typicode.com
```

JSONPlaceholder is used because it supports common RESTful API methods such as:

* GET
* POST
* PUT
* DELETE

It also does not require authentication, which makes it suitable for demonstrating REST API automation testing in Katalon.

---

## REST API Test Coverage

| Test Case      | Method | Endpoint   | Katalon Role | Purpose                         |
| -------------- | ------ | ---------- | ------------ | ------------------------------- |
| TC_GET_POST    | GET    | `/posts/1` | Consumer     | Retrieve and validate post data |
| TC_CREATE_POST | POST   | `/posts`   | Producer     | Create new post data            |
| TC_UPDATE_POST | PUT    | `/posts/1` | Producer     | Update existing post data       |
| TC_DELETE_POST | DELETE | `/posts/1` | Producer     | Delete existing post data       |

---

## REST API Object Repository

| Object Repository | Method | Endpoint                                       |
| ----------------- | ------ | ---------------------------------------------- |
| GET_Post_By_ID    | GET    | `https://jsonplaceholder.typicode.com/posts/1` |
| POST_Create_Post  | POST   | `https://jsonplaceholder.typicode.com/posts`   |
| PUT_Update_Post   | PUT    | `https://jsonplaceholder.typicode.com/posts/1` |
| DELETE_Post       | DELETE | `https://jsonplaceholder.typicode.com/posts/1` |

---

## REST API Validations

### TC_GET_POST

This test validates that Katalon can consume REST API data.

Validation points:

* Response status code is `200`
* Response body is not empty
* `id` equals `1`
* `userId` is not null
* `title` is not null
* `body` is not null

---

### TC_CREATE_POST

This test validates that Katalon can act as an API producer by sending a POST request.

Validation points:

* Response status code is `201`
* `title` equals expected request value
* `body` equals expected request value
* `userId` equals `1`
* Generated `id` is not null

---

### TC_UPDATE_POST

This test validates that Katalon can update data through a PUT request.

Validation points:

* Response status code is `200`
* `id` equals `1`
* `title` equals updated request value
* `body` equals updated request value
* `userId` equals `1`

---

### TC_DELETE_POST

This test validates that Katalon can send a DELETE request.

Validation points:

* Response status code is `200`
* Delete request is executed successfully

---

## Kafka Consumer Testing

### Kafka Provider

This project uses **Aiven Managed Kafka** as the Kafka broker.

Aiven Managed Kafka is used because Docker installation is restricted on the testing machine. Therefore, Kafka is not executed locally using Docker. Instead, the project connects to a cloud-based Kafka broker using SASL_SSL.

---

## Kafka Topic

Kafka topic used in this project:

```text
katalon-test-topic
```

---

## Kafka Consumer Scenario

The Kafka testing flow is:

1. A Kafka topic named `katalon-test-topic` is created in Aiven.
2. A JSON event message is published to the topic.
3. Katalon connects to the Kafka broker using SASL_SSL authentication.
4. Katalon acts as a Kafka consumer.
5. Katalon consumes messages from the configured Kafka topic.
6. Katalon parses the consumed message as JSON.
7. Katalon validates the expected Kafka event payload.

---

## Sample Kafka Message

```json
{
  "eventId": "EVT-001",
  "eventType": "POST_CREATED",
  "title": "Katalon Kafka Consumer Test",
  "source": "Katalon Technical Test"
}
```

---

## Kafka Consumer Validation

Test case:

```text
TC_KAFKA_CONSUMER
```

Validation points:

* Kafka message list is not null
* Kafka message list is not empty
* Message with event type `POST_CREATED` exists
* Consumed Kafka message can be parsed as JSON
* `eventId` equals `EVT-001`
* `eventType` equals `POST_CREATED`
* `title` equals `Katalon Kafka Consumer Test`
* `source` equals `Katalon Technical Test`

---

## Kafka Connection Configuration

Kafka connection values are configured through Katalon Profile variables.

| Variable                  | Description                  |
| ------------------------- | ---------------------------- |
| `KAFKA_BOOTSTRAP_SERVERS` | Aiven Kafka bootstrap server |
| `KAFKA_TOPIC`             | Kafka topic name             |
| `KAFKA_USERNAME`          | Kafka SASL username          |
| `KAFKA_PASSWORD`          | Kafka SASL password          |
| `KAFKA_SECURITY_PROTOCOL` | Kafka security protocol      |
| `KAFKA_SASL_MECHANISM`    | Kafka SASL mechanism         |
| `KAFKA_CA_CERT_PATH`      | Path to Aiven CA certificate |

Example configuration:

```text
KAFKA_BOOTSTRAP_SERVERS = your-kafka-host.aivencloud.com:port
KAFKA_TOPIC = katalon-test-topic
KAFKA_USERNAME = avnadmin
KAFKA_PASSWORD = YOUR_KAFKA_PASSWORD
KAFKA_SECURITY_PROTOCOL = SASL_SSL
KAFKA_SASL_MECHANISM = SCRAM-SHA-256
KAFKA_CA_CERT_PATH = Include/certs/ca.pem
```

> Security Note: Sensitive values such as Kafka password should not be exposed in a public repository. If the repository is public, replace the password with a placeholder and provide the real credential separately if required.

---

## Custom Keyword

Kafka consumer implementation is handled by a custom Katalon keyword:

```text
Keywords/kafka/KafkaCloudConsumerKeyword.groovy
```

This keyword is responsible for:

* Creating Kafka consumer configuration
* Connecting to Aiven Kafka using SASL_SSL
* Loading the Aiven CA certificate
* Subscribing to Kafka topic
* Polling messages from Kafka
* Returning consumed messages to the test case

---

## Kafka Client Dependency

Kafka client dependency is added in `build.gradle`:

```gradle
dependencies {
  implementation 'org.apache.kafka:kafka-clients:3.6.1'
}
```

If Katalon does not automatically resolve the dependency, the Kafka client JAR can be added manually through:

```text
Project > Settings > Library Management > Add External JARs
```

Required JAR:

```text
kafka-clients-3.6.1.jar
```

---

## Test Suite

Main test suite:

```text
TS_REST_API_AND_KAFKA_CONSUMER
```

Test case execution order:

| No | Test Case         | Purpose                                     |
| -- | ----------------- | ------------------------------------------- |
| 1  | TC_GET_POST       | REST API consumer validation                |
| 2  | TC_CREATE_POST    | REST API producer validation through POST   |
| 3  | TC_UPDATE_POST    | REST API producer validation through PUT    |
| 4  | TC_DELETE_POST    | REST API producer validation through DELETE |
| 5  | TC_KAFKA_CONSUMER | Kafka consumer validation                   |

---

## Test Execution Result

Latest execution result:

```text
Test Suite: TS_REST_API_AND_KAFKA_CONSUMER
Result: 5 Passed, 0 Failed, 0 Error
```

Test coverage:

* REST API GET as consumer
* REST API POST as producer
* REST API PUT as producer
* REST API DELETE as producer
* Kafka topic message consumption as consumer

---

## How to Run the Project

### 1. Clone the repository

```bash
git clone <repository-url>
```

### 2. Open project in Katalon Studio

Open Katalon Studio and select this project folder.

### 3. Configure Kafka profile variables

Open:

```text
Profiles > default
```

Update the Kafka variables based on the active Kafka broker configuration.

Required variables:

```text
KAFKA_BOOTSTRAP_SERVERS
KAFKA_TOPIC
KAFKA_USERNAME
KAFKA_PASSWORD
KAFKA_SECURITY_PROTOCOL
KAFKA_SASL_MECHANISM
KAFKA_CA_CERT_PATH
```

### 4. Verify CA certificate path

Make sure the Aiven CA certificate exists in:

```text
Include/certs/ca.pem
```

Or update `KAFKA_CA_CERT_PATH` according to the correct file location.

### 5. Run the test suite

Run:

```text
Test Suites/TS_REST_API_AND_KAFKA_CONSUMER
```

Expected result:

```text
5 Passed, 0 Failed, 0 Error
```

---

## Important Notes

* REST API testing uses JSONPlaceholder because it supports GET, POST, PUT, and DELETE without authentication.
* Kafka testing uses Aiven Managed Kafka, not local Docker Kafka.
* Aiven Managed Kafka is used due to installation restrictions on the testing machine.
* Kafka consumer testing uses SASL_SSL authentication and CA certificate validation.
* Sensitive Kafka credentials should not be exposed in a public repository.
* If credentials are not committed, they must be configured manually before running the Kafka consumer test.

---

## Submission Note

This project demonstrates:

1. Katalon as REST API consumer using GET request.
2. Katalon as REST API producer using POST, PUT, and DELETE requests.
3. Katalon as Kafka consumer using Aiven Managed Kafka.
4. Response validation and Kafka message payload validation.
5. Complete test suite execution with all test cases passed.