# Camel JBang platform-http sample

## Overview

Runs a Camel platform-HTTP route and verifies the HTTP response with Citrus.

## Sample contract

**Purpose**: Runs a Camel platform-HTTP route and verifies the HTTP response with Citrus.

**Modules**: `citrus-camel`, `citrus-http`, `citrus-jbang-connector`.

**Runtime**: `jbang`.

**DSL coverage**: Java, XML, YAML, Groovy, and feature. The `.feature` file is an executable DSL entry and is included in CI.

**Prerequisites**: JDK 21 or newer. JBang CLI with the Citrus and Camel catalogs trusted (`jbang trust add https://github.com/citrusframework/citrus/` and `jbang trust add https://github.com/apache/camel/`). No container runtime is required.

**Run from repository root**:

```shell
cd jbang/platform-http
jbang citrus@citrusframework/citrus run PlatformHttpServerTest.java
jbang citrus@citrusframework/citrus run platform-http-server.citrus.it.xml
jbang citrus@citrusframework/citrus run platform-http-server.citrus.it.yaml
jbang citrus@citrusframework/citrus run platform-http-server.citrus.groovy
jbang citrus@citrusframework/citrus run platform-http-server.feature
```

**Copy out**: Copied JBang samples need no Maven install or repository wrapper.

```shell
cp -R jbang/platform-http /tmp/citrus-jbang-platform-http
cd /tmp/citrus-jbang-platform-http
jbang citrus@citrusframework/citrus run PlatformHttpServerTest.java
jbang citrus@citrusframework/citrus run platform-http-server.citrus.it.xml
jbang citrus@citrusframework/citrus run platform-http-server.citrus.it.yaml
jbang citrus@citrusframework/citrus run platform-http-server.citrus.groovy
jbang citrus@citrusframework/citrus run platform-http-server.feature
```
