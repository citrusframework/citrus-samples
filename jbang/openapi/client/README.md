# Camel JBang openapi-client sample

## Overview

Runs a Camel OpenAPI client against a Citrus HTTP server simulated from the Petstore spec.

## Sample contract

**Purpose**: Runs a Camel OpenAPI client against a Citrus HTTP server simulated from the Petstore spec.

**Modules**: `citrus-camel`, `citrus-openapi`, `citrus-jbang-connector`.

**Runtime**: `jbang`.

**DSL coverage**: Java, XML, YAML, and Groovy.

**Prerequisites**: JDK 21 or newer. JBang CLI with the Citrus and Camel catalogs trusted (`jbang trust add https://github.com/citrusframework/citrus/` and `jbang trust add https://github.com/apache/camel/`). No container runtime is required.

**Run from repository root**:

```shell
cd jbang/openapi/client
jbang citrus@citrusframework/citrus run OpenApiClientTest.java
jbang citrus@citrusframework/citrus run open-api-client.citrus.it.xml
jbang citrus@citrusframework/citrus run open-api-client.citrus.it.yaml
jbang citrus@citrusframework/citrus run open-api-client.citrus.groovy
```

**Copy out**: Copied JBang samples need no Maven install or repository wrapper.

```shell
cp -R jbang/openapi/client /tmp/citrus-jbang-openapi-client
cd /tmp/citrus-jbang-openapi-client
jbang citrus@citrusframework/citrus run OpenApiClientTest.java
jbang citrus@citrusframework/citrus run open-api-client.citrus.it.xml
jbang citrus@citrusframework/citrus run open-api-client.citrus.it.yaml
jbang citrus@citrusframework/citrus run open-api-client.citrus.groovy
```
