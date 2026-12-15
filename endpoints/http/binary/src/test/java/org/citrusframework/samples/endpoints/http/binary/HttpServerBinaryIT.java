/*
 * Copyright 2006-2017 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.citrusframework.samples.endpoints.http.binary;

import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

import org.apache.hc.core5.http.ContentType;
import org.citrusframework.annotations.CitrusTest;
import org.citrusframework.annotations.CitrusTestSource;
import org.citrusframework.api.common.TestLoader;
import org.citrusframework.dsl.TestActionSupport;
import org.citrusframework.http.client.HttpClient;
import org.citrusframework.http.server.HttpServer;
import org.citrusframework.message.DefaultMessage;
import org.citrusframework.message.MessageType;
import org.citrusframework.testng.spring.TestNGCitrusSpringSupport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Test;

/**
 * Shows how a Citrus Http server mock delivers raw bytes unchanged.
 * <p>
 * Three switches must be set together on each binary message:
 * the payload as {@code byte[]} in a {@link DefaultMessage}, the message type
 * {@link MessageType#BINARY} and the content type. Arbitrary media types also need
 * to be registered as binary media types on the endpoints (see {@link EndpointConfig}).
 */
public class HttpServerBinaryIT extends TestNGCitrusSpringSupport implements TestActionSupport {

    private static final String MEDIA_TYPE_APPLICATION_CUSTOM = "application/custom";

    @Autowired
    private HttpClient binaryClient;

    @Autowired
    private HttpServer binaryServer;

    @Test
    @CitrusTest
    public void testHttpServerBinary() throws Exception {
        // Bytes that no text processing may touch: NUL, 0xFF and a literal variable placeholder.
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        out.write("$&%!!${notAVariable}".getBytes(StandardCharsets.UTF_8));
        out.write(0x00);
        out.write(0xFF);
        byte[] binaryData = out.toByteArray();

        $(http()
            .client(binaryClient)
            .send()
            .post("/echo")
            .fork(true)
            .message(new DefaultMessage(binaryData))
            .type(MessageType.BINARY)
            .contentType(ContentType.APPLICATION_OCTET_STREAM.getMimeType())
            .accept(ContentType.APPLICATION_OCTET_STREAM.getMimeType()));

        $(http()
            .server(binaryServer)
            .receive()
            .post("/echo")
            .message(new DefaultMessage(binaryData))
            .type(MessageType.BINARY)
            .contentType(ContentType.APPLICATION_OCTET_STREAM.getMimeType())
            .accept(ContentType.APPLICATION_OCTET_STREAM.getMimeType()));

        $(http()
            .server(binaryServer)
            .send()
            .response(HttpStatus.OK)
            .message(new DefaultMessage(binaryData))
            .type(MessageType.BINARY)
            .contentType(ContentType.APPLICATION_OCTET_STREAM.getMimeType()));

        $(http()
            .client(binaryClient)
            .receive()
            .response(HttpStatus.OK)
            .message(new DefaultMessage(binaryData))
            .type(MessageType.BINARY)
            .contentType(ContentType.APPLICATION_OCTET_STREAM.getMimeType()));
    }

    @Test
    @CitrusTest
    public void testCustomMediaTypeAndEncoding() {
        byte[] binaryDataUtf8 = "$&%!!Äöü".getBytes(StandardCharsets.UTF_8);
        byte[] binaryDataLatin1 = "$&%!!Äöü".getBytes(Charset.forName("latin1"));

        $(http()
            .client(binaryClient)
            .send()
            .post("/custom")
            .fork(true)
            .message(new DefaultMessage(binaryDataUtf8))
            .type(MessageType.BINARY)
            .contentType(MEDIA_TYPE_APPLICATION_CUSTOM)
            .accept(MEDIA_TYPE_APPLICATION_CUSTOM));

        $(http()
            .server(binaryServer)
            .receive()
            .post("/custom")
            .message(new DefaultMessage(binaryDataUtf8))
            .type(MessageType.BINARY)
            .contentType(MEDIA_TYPE_APPLICATION_CUSTOM)
            .accept(MEDIA_TYPE_APPLICATION_CUSTOM));

        $(http()
            .server(binaryServer)
            .send()
            .response(HttpStatus.OK)
            .message(new DefaultMessage(binaryDataLatin1))
            .type(MessageType.BINARY)
            .contentType(MEDIA_TYPE_APPLICATION_CUSTOM));

        $(http()
            .client(binaryClient)
            .receive()
            .response(HttpStatus.OK)
            .message(new DefaultMessage(binaryDataLatin1))
            .type(MessageType.BINARY)
            .contentType(MEDIA_TYPE_APPLICATION_CUSTOM));
    }

    @Test
    @CitrusTestSource(type = TestLoader.GROOVY, sources = {
            "classpath:org/citrusframework/samples/endpoints/http/binary/http-server-binary.citrus.groovy" })
    public void testHttpServerBinaryGroovy() {
    }

}
