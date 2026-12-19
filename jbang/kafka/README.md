# Camel JBang kafka sample

## Overview

Runs a Camel Kafka consumer against a Testcontainers broker and verifies the message.

## Sample contract

**Purpose**: Runs a Camel Kafka consumer against a Testcontainers broker and verifies the message.

**Modules**: `citrus-camel`, `citrus-kafka`, `citrus-testcontainers`.

**Runtime**: `jbang`.

**DSL coverage**: Java, XML, YAML, Groovy, and feature. The `.feature` file is an executable DSL entry and is included in CI.

**Prerequisites**: JDK 21 or newer. JBang CLI with the Citrus and Camel catalogs trusted (`jbang trust add https://github.com/citrusframework/citrus/` and `jbang trust add https://github.com/apache/camel/`). Docker is required for the Kafka container.

**Run from repository root**:

```shell
cd jbang/kafka
jbang citrus@citrusframework/citrus run KafkaConsumerTest.java
jbang citrus@citrusframework/citrus run kafka-consumer.citrus.it.xml
jbang citrus@citrusframework/citrus run kafka-consumer.citrus.it.yaml
jbang citrus@citrusframework/citrus run kafka-consumer.citrus.groovy
jbang citrus@citrusframework/citrus run kafka-consumer.feature
```

**Copy out**: Copied JBang samples need no Maven install or repository wrapper.

```shell
cp -R jbang/kafka /tmp/citrus-jbang-kafka
cd /tmp/citrus-jbang-kafka
jbang citrus@citrusframework/citrus run KafkaConsumerTest.java
jbang citrus@citrusframework/citrus run kafka-consumer.citrus.it.xml
jbang citrus@citrusframework/citrus run kafka-consumer.citrus.it.yaml
jbang citrus@citrusframework/citrus run kafka-consumer.citrus.groovy
jbang citrus@citrusframework/citrus run kafka-consumer.feature
```
