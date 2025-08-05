package org.acme.microservicecamel.config;

import org.apache.camel.component.servlet.CamelHttpTransportServlet;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
public class ServletConfig {

    /**
     * Class to configure servlet.
     */

    @Component
    public class ServletRegistrationConfig {

        @Bean
        public ServletRegistrationBean<CamelHttpTransportServlet> servletServletRegistrationBean() {

            ServletRegistrationBean<CamelHttpTransportServlet> registration = new ServletRegistrationBean<>(new CamelHttpTransportServlet(), "/api/*");
            registration.setName("CamelServlet");
            return registration;
        }
    }

}


