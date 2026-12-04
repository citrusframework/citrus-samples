/*
 * Copyright 2006-2010 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.citrusframework.samples.showcases.bookstore.endpoint;

import org.springframework.messaging.MessagingException;
import org.springframework.ws.soap.server.endpoint.SoapFaultDefinition;
import org.springframework.ws.soap.server.endpoint.SoapFaultMappingExceptionResolver;

/**
 * {@link SoapFaultMappingExceptionResolver} that unwraps {@link MessagingException}
 * causes before matching the exception mappings.
 *
 * <p>Since Spring Integration 7.1.2 the web service inbound gateway wraps endpoint
 * exceptions in a generic {@code MessagingException} ("Failed to process a WebService
 * message"). The plain resolver only walks the superclass chain, so mapped business
 * exceptions (e.g. {@code UnknownBookException}) no longer match and every fault falls
 * back to the default fault. Unwrapping restores the mapped faults.
 */
public class UnwrappingSoapFaultMappingExceptionResolver extends SoapFaultMappingExceptionResolver {

    @Override
    protected SoapFaultDefinition getFaultDefinition(Object endpoint, Exception ex) {
        Exception unwrapped = unwrap(ex);
        SoapFaultDefinition definition = super.getFaultDefinition(endpoint, unwrapped);
        if (definition != null && unwrapped != ex && definition.getFaultStringOrReason() == null
                && unwrapped.getMessage() != null) {
            SoapFaultDefinition withMessage = new SoapFaultDefinition();
            withMessage.setFaultCode(definition.getFaultCode());
            withMessage.setLocale(definition.getLocale());
            withMessage.setFaultStringOrReason(unwrapped.getMessage());
            return withMessage;
        }
        return definition;
    }

    private Exception unwrap(Exception ex) {
        Throwable current = ex;
        while (current instanceof MessagingException && current.getCause() instanceof Exception cause
                && cause != current) {
            current = cause;
        }
        return (Exception) current;
    }
}
