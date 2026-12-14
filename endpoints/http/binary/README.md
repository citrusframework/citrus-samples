Binary Http sample ![Logo][1]
==============

A Citrus Http server mock usually answers with text payloads. Text payloads always go through charset conversion and Citrus variable replacement, so the bytes on the wire are not necessarily the bytes written in the test. This sample shows the opposite: a mock server that delivers a fixed `byte[]` payload unchanged, with no variable replacement.

Objectives
---------

We want the server to send raw bytes exactly as defined in the test code, for an arbitrary content type. Three switches must be set together on every binary message:

1. The payload as `byte[]` in a `DefaultMessage` (the HTTP DSL has no `body(byte[])` method; `body(String)` re-encodes text).
2. `type(MessageType.BINARY)` so the binary message processor passes the bytes through instead of converting them to a replacement-processed String.
3. `contentType(...)` with the desired mime type.

```java
$(http()
    .server(binaryServer)
    .send()
    .response(HttpStatus.OK)
    .message(new DefaultMessage(binaryData))
    .type(MessageType.BINARY)
    .contentType(ContentType.APPLICATION_OCTET_STREAM.getMimeType()));
```

For non-default mime types the type must also be registered on the endpoints via `binaryMediaTypes`. The default list (application/octet-stream, application/pdf, image/gif, image/jpeg, image/png, application/zip) is replaced by that setting, so repeat the defaults and add your own type, as shown in `EndpointConfig`:

```java
private List<MediaType> binaryMediaTypes() {
    return List.of(
        MediaType.APPLICATION_OCTET_STREAM,
        MediaType.APPLICATION_PDF,
        MediaType.IMAGE_GIF,
        MediaType.IMAGE_JPEG,
        MediaType.IMAGE_PNG,
        MediaType.valueOf("application/zip"),
        MediaType.valueOf("application/custom"));
}
```

The sample covers:

- `testHttpServerBinary` — octet-stream payload containing NUL, 0xFF and a literal `${notAVariable}` placeholder, sent and received unchanged in both directions.
- `testCustomMediaTypeAndEncoding` — custom `application/custom` media type with different byte encodings for request (UTF-8) and response (latin1).

### Sending a file/resource instead of a byte[]

On Citrus versions containing the fix for issue #2188, a resource can be sent directly without variable replacement:

```java
.message()
.type(MessageType.BINARY)   // must come before body(resource)
.body(Resources.fromClasspath("data/response.bin"))
.contentType("application/octet-stream")
```

`Resources` accepts classpath and file system locations, a `java.io.File`, a URL or a `byte[]`. Note: this resource variant needs the #2188 fix and therefore does **not** work with Citrus 5.2.1 (the version this sample is pinned to); on 5.2.1 the send fails with `No HttpMessageConverter for ... Resources$ClasspathResource`. Use the `byte[]` variant above on 5.2.1, or read the file into a `byte[]` yourself.

There is no XML/YAML variant for this scenario: declarative tests define text bodies, while delivering raw `byte[]` payloads is a Java DSL feature.

Run
---------

The sample application uses Maven as build tool. So you can compile, package and test the
sample with Maven.
 
     mvn clean verify -Dsystem.under.test.mode=embedded
    
This executes the complete Maven build lifecycle.

During the build you will see Citrus performing some integration tests.

Citrus test
---------

Execute all Citrus tests by calling

     mvn verify

You can also pick a single test by calling

     mvn verify -Dit.test=<testname>

You should see Citrus performing several tests with lots of debugging output in your terminal. 
And of course green tests at the very end of the build.

Of course you can also start the Citrus tests from your favorite IDE.
Just start the Citrus test using the TestNG IDE integration in IntelliJ, Eclipse or Netbeans.

Further information
---------

For more information on Citrus see [www.citrusframework.org][2], including
a complete [reference manual][3].

 [1]: https://citrusframework.org/img/brand-logo.png "Citrus"
 [2]: https://citrusframework.org
 [3]: https://citrusframework.org/reference/html/
 [4]: https://citrusframework.org/reference/html#http

## Sample contract

- **Purpose:** Deliver fixed raw byte[] HTTP responses unchanged.
- **Modules:** `citrus-http`.
- **Runtime:** TestNG (`testng`).
- **DSLs:** Java.
- **Prerequisites:** JDK 21+ and Maven 3.9+ for a copied Maven sample.

Run from the repository root:

```shell
./mvnw -f endpoints/http/binary/pom.xml clean verify -Dsystem.under.test.mode=embedded
```

Copy this complete sample root outside the repository. No aggregator parent installation is required:

```shell
cp -R endpoints/http/binary /tmp/citrus-endpoints-http-binary
cd /tmp/citrus-endpoints-http-binary
mvn clean verify -Dsystem.under.test.mode=embedded
```