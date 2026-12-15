package org.citrusframework.samples.endpoints.http.binary

import java.nio.charset.StandardCharsets

import org.apache.hc.core5.http.ContentType
import org.citrusframework.message.DefaultMessage
import org.citrusframework.message.MessageType
import org.springframework.http.HttpStatus

given:
    ByteArrayOutputStream out = new ByteArrayOutputStream()
    out.write('$&%!!${notAVariable}'.getBytes(StandardCharsets.UTF_8))
    out.write(0x00)
    out.write(0xFF)
    byte[] binaryData = out.toByteArray()

when:
    $(http()
        .client(binaryClient)
        .send()
        .post("/echo")
        .fork(true)
        .message(new DefaultMessage(binaryData))
        .type(MessageType.BINARY)
        .contentType(ContentType.APPLICATION_OCTET_STREAM.getMimeType())
        .accept(ContentType.APPLICATION_OCTET_STREAM.getMimeType()))

    $(http()
        .server(binaryServer)
        .receive()
        .post("/echo")
        .message(new DefaultMessage(binaryData))
        .type(MessageType.BINARY)
        .contentType(ContentType.APPLICATION_OCTET_STREAM.getMimeType())
        .accept(ContentType.APPLICATION_OCTET_STREAM.getMimeType()))

    $(http()
        .server(binaryServer)
        .send()
        .response(HttpStatus.OK)
        .message(new DefaultMessage(binaryData))
        .type(MessageType.BINARY)
        .contentType(ContentType.APPLICATION_OCTET_STREAM.getMimeType()))

then:
    $(http()
        .client(binaryClient)
        .receive()
        .response(HttpStatus.OK)
        .message(new DefaultMessage(binaryData))
        .type(MessageType.BINARY)
        .contentType(ContentType.APPLICATION_OCTET_STREAM.getMimeType()))
