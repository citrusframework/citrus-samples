# Camel JBang postgresql sample

## Overview

Runs a Camel HTTP-to-PostgreSQL Kamelet sink and validates the persisted row with Citrus SQL.

## Sample contract

**Purpose**: Runs a Camel HTTP-to-PostgreSQL Kamelet sink and validates the persisted row with Citrus SQL.

**Modules**: `citrus-camel`, `citrus-sql`, `citrus-testcontainers`.

**Runtime**: `jbang`.

**DSL coverage**: Java, XML, YAML, Groovy, and feature. The `.feature` file is an executable DSL entry and is included in CI.

**Prerequisites**: JDK 21 or newer. JBang CLI with the Citrus and Camel catalogs trusted (`jbang trust add https://github.com/citrusframework/citrus/` and `jbang trust add https://github.com/apache/camel/`). Docker is required for the PostgreSQL container.

**Run from repository root**:

```shell
cd jbang/postgresql
jbang citrus@citrusframework/citrus run HttpToPostgreSQLTest.java
jbang citrus@citrusframework/citrus run http-to-postgresql.citrus.it.xml
jbang citrus@citrusframework/citrus run http-to-postgresql.citrus.it.yaml
jbang citrus@citrusframework/citrus run http-to-postgresql.citrus.groovy
jbang citrus@citrusframework/citrus run http-to-postgresql.feature
```

**Copy out**: Copied JBang samples need no Maven install or repository wrapper.

```shell
cp -R jbang/postgresql /tmp/citrus-jbang-postgresql
cd /tmp/citrus-jbang-postgresql
jbang citrus@citrusframework/citrus run HttpToPostgreSQLTest.java
jbang citrus@citrusframework/citrus run http-to-postgresql.citrus.it.xml
jbang citrus@citrusframework/citrus run http-to-postgresql.citrus.it.yaml
jbang citrus@citrusframework/citrus run http-to-postgresql.citrus.groovy
jbang citrus@citrusframework/citrus run http-to-postgresql.feature
```
