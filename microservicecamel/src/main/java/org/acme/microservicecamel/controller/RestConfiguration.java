package org.acme.microservicecamel.controller;

import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.rest.RestBindingMode;
import org.springframework.stereotype.Component;

@Component
public class RestConfiguration extends RouteBuilder {
    @Override
    public void configure(){

        restConfiguration()
                .component("servlet")
                .bindingMode(RestBindingMode.json)
                .contextPath("/api")
                .port(8080)//base path para endpoint
                .dataFormatProperty("prettyPrint", "true");

    }


}
