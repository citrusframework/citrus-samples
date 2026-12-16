# Camel JBang knative sample

## Overview

Runs a Camel Knative source and verifies a CloudEvent through a local broker.

This sample uses an in-process Citrus HTTP broker rather than a real Kubernetes cluster.

## Sample contract

**Purpose**: Runs a Camel Knative source and verifies a CloudEvent through a local broker.

**Modules**: `citrus-camel`, `citrus-knative`.

**Runtime**: `jbang`.

**DSL coverage**: Java, XML, YAML, and Groovy.

**Prerequisites**: JDK 21 or newer. JBang CLI with the Citrus and Camel catalogs trusted (`jbang trust add https://github.com/citrusframework/citrus/` and `jbang trust add https://github.com/apache/camel/`). No container runtime is required; the sample uses an in-process Citrus HTTP broker rather than a real Kubernetes cluster.

**Run from repository root**:

```shell
cd jbang/knative
jbang citrus@citrusframework/citrus run KnativeSourceTest.java
jbang citrus@citrusframework/citrus run knative-source.citrus.it.xml
jbang citrus@citrusframework/citrus run knative-source.citrus.it.yaml
jbang citrus@citrusframework/citrus run knative-source.citrus.groovy
```

**Copy out**: Copied JBang samples need no Maven install or repository wrapper.

```shell
cp -R jbang/knative /tmp/citrus-jbang-knative
cd /tmp/citrus-jbang-knative
jbang citrus@citrusframework/citrus run KnativeSourceTest.java
jbang citrus@citrusframework/citrus run knative-source.citrus.it.xml
jbang citrus@citrusframework/citrus run knative-source.citrus.it.yaml
jbang citrus@citrusframework/citrus run knative-source.citrus.groovy
```
