# Camel JBang mqtt sample

## Overview

Runs a Camel MQTT Kamelet source and verifies content-based routing.

## Sample contract

**Purpose**: Runs a Camel MQTT Kamelet source and verifies content-based routing.

**Modules**: `citrus-camel`, `citrus-testcontainers`.

**Runtime**: `jbang`.

**DSL coverage**: Java, XML, YAML, and Groovy.

**Prerequisites**: JDK 21 or newer. JBang CLI with the Citrus and Camel catalogs trusted (`jbang trust add https://github.com/citrusframework/citrus/` and `jbang trust add https://github.com/apache/camel/`). Docker is required for the Eclipse Mosquitto container.

**Run from repository root**:

```shell
cd jbang/mqtt
jbang citrus@citrusframework/citrus run MqttCamelTest.java
jbang citrus@citrusframework/citrus run mqtt-camel.citrus.it.xml
jbang citrus@citrusframework/citrus run mqtt-camel.citrus.it.yaml
jbang citrus@citrusframework/citrus run mqtt-camel.citrus.groovy
```

**Copy out**: Copied JBang samples need no Maven install or repository wrapper.

```shell
cp -R jbang/mqtt /tmp/citrus-jbang-mqtt
cd /tmp/citrus-jbang-mqtt
jbang citrus@citrusframework/citrus run MqttCamelTest.java
jbang citrus@citrusframework/citrus run mqtt-camel.citrus.it.xml
jbang citrus@citrusframework/citrus run mqtt-camel.citrus.it.yaml
jbang citrus@citrusframework/citrus run mqtt-camel.citrus.groovy
```
