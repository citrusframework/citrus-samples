# Camel JBang openapi-server sample

## Overview

Runs a Camel OpenAPI REST service and validates operations with a Citrus OpenAPI client.

## Sample contract

**Purpose**: Runs a Camel OpenAPI REST service and validates operations with a Citrus OpenAPI client.

**Modules**: `citrus-camel`, `citrus-openapi`, `citrus-jbang-connector`.

**Runtime**: `jbang`.

**DSL coverage**: Java, XML, YAML, Groovy, and feature. The `.feature` file is an executable DSL entry and is included in CI.

**Prerequisites**: JDK 21 or newer. JBang CLI with the Citrus and Camel catalogs trusted (`jbang trust add https://github.com/citrusframework/citrus/` and `jbang trust add https://github.com/apache/camel/`). No container runtime is required.

**Run from repository root**:

```shell
cd jbang/openapi/server
jbang citrus@citrusframework/citrus run PetstoreTest.java
jbang citrus@citrusframework/citrus run petstore.citrus.it.xml
jbang citrus@citrusframework/citrus run petstore.citrus.it.yaml
jbang citrus@citrusframework/citrus run petstore.citrus.groovy
jbang citrus@citrusframework/citrus run petstore.feature
```

**Copy out**: Copied JBang samples need no Maven install or repository wrapper.

```shell
cp -R jbang/openapi/server /tmp/citrus-jbang-openapi-server
cd /tmp/citrus-jbang-openapi-server
jbang citrus@citrusframework/citrus run PetstoreTest.java
jbang citrus@citrusframework/citrus run petstore.citrus.it.xml
jbang citrus@citrusframework/citrus run petstore.citrus.it.yaml
jbang citrus@citrusframework/citrus run petstore.citrus.groovy
jbang citrus@citrusframework/citrus run petstore.feature
```
