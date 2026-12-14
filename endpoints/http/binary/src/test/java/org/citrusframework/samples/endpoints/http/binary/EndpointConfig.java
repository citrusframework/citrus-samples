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

import java.util.List;

import org.citrusframework.dsl.endpoint.CitrusEndpoints;
import org.citrusframework.http.client.HttpClient;
import org.citrusframework.http.server.HttpServer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;

/**
 * Http client and server endpoints with binary media types registered.
 * <p>
 * The default binary media types are application/octet-stream, application/pdf,
 * image/gif, image/jpeg, image/png and application/zip. Setting binary media types
 * on an endpoint replaces that default list, so the defaults are repeated here and
 * the custom application/custom type is added on top.
 */
@Configuration
public class EndpointConfig {

    @Bean
    public HttpClient binaryClient() {
        return CitrusEndpoints
            .http()
                .client()
                .requestUrl("http://localhost:8080")
                .binaryMediaTypes(binaryMediaTypes())
            .build();
    }

    @Bean
    public HttpServer binaryServer() {
        return CitrusEndpoints
            .http()
                .server()
                .port(8080)
                .timeout(10000)
                .autoStart(true)
                .binaryMediaTypes(binaryMediaTypes())
            .build();
    }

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
}
