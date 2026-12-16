# Camel JBang samples

This directory contains standalone Apache Camel JBang samples tested with Citrus JBang. They import Camel integrations, start local infrastructure, and verify messages with Citrus actions.

The samples in this directory are outside the Maven reactor. Run them directly with the JBang CLI from each sample directory. There are no `pom.xml` files under `jbang/`.

## Samples

| Sample | Purpose | Main Citrus modules | DSL coverage | Docker |
|---|---|---|---|---|
| [aws/](aws/) | Runs a Camel AWS S3 Kamelet source against LocalStack and verifies logged messages | `citrus-camel`, `citrus-testcontainers` | Java, XML, YAML, Groovy, feature | Yes (LocalStack) |
| [kafka/](kafka/) | Runs a Camel Kafka consumer against a Testcontainers broker and verifies the message | `citrus-camel`, `citrus-kafka`, `citrus-testcontainers` | Java, XML, YAML, Groovy, feature | Yes (Kafka) |
| [knative/](knative/) | Runs a Camel Knative source and verifies a CloudEvent through a local broker | `citrus-camel`, `citrus-knative` | Java, XML, YAML, Groovy | No (in-process broker) |
| [mqtt/](mqtt/) | Runs a Camel MQTT Kamelet source and verifies content-based routing | `citrus-camel`, `citrus-testcontainers` | Java, XML, YAML, Groovy | Yes (Eclipse Mosquitto) |
| [openapi/client/](openapi/client/) | Runs a Camel OpenAPI client against a Citrus HTTP server simulated from the Petstore spec | `citrus-camel`, `citrus-openapi`, `citrus-jbang-connector` | Java, XML, YAML, Groovy | No |
| [openapi/server/](openapi/server/) | Runs a Camel OpenAPI REST service and validates operations with a Citrus OpenAPI client | `citrus-camel`, `citrus-openapi`, `citrus-jbang-connector` | Java, XML, YAML, Groovy, feature | No |
| [platform-http/](platform-http/) | Runs a Camel platform-HTTP route and verifies the HTTP response with Citrus | `citrus-camel`, `citrus-http`, `citrus-jbang-connector` | Java, XML, YAML, Groovy, feature | No |
| [postgresql/](postgresql/) | Runs a Camel HTTP-to-PostgreSQL Kamelet sink and validates the persisted row with Citrus SQL | `citrus-camel`, `citrus-sql`, `citrus-testcontainers` | Java, XML, YAML, Groovy, feature | Yes (PostgreSQL) |

Five samples have an executable `.feature` file: `aws`, `kafka`, `openapi/server`, `platform-http`, and `postgresql`. The `feature` DSL entry is included in CI for those samples. The `knative` sample uses an in-process Citrus HTTP broker rather than a real Kubernetes cluster.

## Prerequisites

- JDK 21 or newer, with `JAVA_HOME` pointing to the JDK.
- The [JBang CLI](https://www.jbang.dev/) on your `PATH`.
- Trusted Citrus and Camel JBang catalogs:

  ```shell
  jbang trust add https://github.com/citrusframework/citrus/
  jbang trust add https://github.com/apache/camel/
  ```

- Docker for the container-backed samples `aws`, `kafka`, `mqtt`, and `postgresql`.

## Run samples

Run a sample from its directory. For example, the `platform-http` sample supports all five DSL entries:

```shell
cd jbang/platform-http
jbang citrus@citrusframework/citrus run PlatformHttpServerTest.java
jbang citrus@citrusframework/citrus run platform-http-server.citrus.it.xml
jbang citrus@citrusframework/citrus run platform-http-server.citrus.it.yaml
jbang citrus@citrusframework/citrus run platform-http-server.citrus.groovy
jbang citrus@citrusframework/citrus run platform-http-server.feature
```

Each leaf README lists the exact files and commands for that sample. Run samples sequentially when they bind fixed ports.

## Versions

The samples pin Citrus `5.2.1` in their local `jbang.properties` files. Apache Camel `4.23.0` is pinned explicitly only in the AWS and MQTT samples; the other samples rely on Camel obtained through Citrus `5.2.1` and the Camel JBang catalog resolved at runtime. The PostgreSQL sample uses the PostgreSQL driver `42.7.3`.
