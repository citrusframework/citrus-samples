# Camel JBang aws sample

## Overview

Runs a Camel AWS S3 Kamelet source against LocalStack and verifies logged messages.

## Sample contract

**Purpose**: Runs a Camel AWS S3 Kamelet source against LocalStack and verifies logged messages.

**Modules**: `citrus-camel`, `citrus-testcontainers`.

**Runtime**: `jbang`.

**DSL coverage**: Java, XML, YAML, Groovy, and feature. The `.feature` file is an executable DSL entry and is included in CI.

**Prerequisites**: JDK 21 or newer. JBang CLI with the Citrus and Camel catalogs trusted (`jbang trust add https://github.com/citrusframework/citrus/` and `jbang trust add https://github.com/apache/camel/`). Docker is required for the LocalStack container.

**Run from repository root**:

```shell
cd jbang/aws
jbang citrus@citrusframework/citrus run AwsS3ConsumerTest.java
jbang citrus@citrusframework/citrus run aws-s3-consumer.citrus.it.xml
jbang citrus@citrusframework/citrus run aws-s3-consumer.citrus.it.yaml
jbang citrus@citrusframework/citrus run aws-s3-consumer.citrus.groovy
jbang citrus@citrusframework/citrus run aws-s3-consumer.feature
```

**Copy out**: Copied JBang samples need no Maven install or repository wrapper.

```shell
cp -R jbang/aws /tmp/citrus-jbang-aws
cd /tmp/citrus-jbang-aws
jbang citrus@citrusframework/citrus run AwsS3ConsumerTest.java
jbang citrus@citrusframework/citrus run aws-s3-consumer.citrus.it.xml
jbang citrus@citrusframework/citrus run aws-s3-consumer.citrus.it.yaml
jbang citrus@citrusframework/citrus run aws-s3-consumer.citrus.groovy
jbang citrus@citrusframework/citrus run aws-s3-consumer.feature
```
