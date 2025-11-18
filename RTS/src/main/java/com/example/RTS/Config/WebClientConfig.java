package com.example.RTS.Config;

//// src/main/java/com/example/RTS/config/WebClientConfig.java

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient employeeWebClient() {
        return WebClient.builder()
                .baseUrl("http://localhost:8080/")
                .build();
    }
}

//
//package com.example.RTS.WebClientConfig;
//
//import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.boot.web.servlet.ServletRegistrationBean;
//import org.springframework.context.ApplicationContext;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.core.io.ClassPathResource;
//
//import org.springframework.ws.config.annotation.EnableWs;
//import org.springframework.ws.config.annotation.WsConfigurerAdapter;
//import org.springframework.ws.transport.http.MessageDispatcherServlet;
//import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
//import org.springframework.xml.xsd.SimpleXsdSchema;
//import org.springframework.xml.xsd.XsdSchema;
//
//import org.springframework.web.reactive.function.client.WebClient;

//@Configuration
//@EnableWs
//public class WebClientConfig extends WsConfigurerAdapter {
//
//    // ******** SOAP CONFIG ********
//
//    @Bean
//    public ServletRegistrationBean<MessageDispatcherServlet> messageServletRegistrationBean(
//            ApplicationContext applicationContext) {
//
//        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
//        servlet.setApplicationContext(applicationContext);
//        servlet.setTransformWsdlLocations(true);
//
//        // SOAP endpoint base path
//        return new ServletRegistrationBean<>(servlet, "/genws/*");
//    }
//
//    @Bean(name = "gen")
//    public DefaultWsdl11Definition defaultWsdl11Definition(XsdSchema calculatorSchema) {
//        DefaultWsdl11Definition wsdl11 = new DefaultWsdl11Definition();
//        wsdl11.setPortTypeName("genPort");
//        wsdl11.setLocationUri("/genws");   // SOAP endpoint
//        wsdl11.setTargetNamespace("http://ws.intothespring.developerhut.com");
//        wsdl11.setSchema(calculatorSchema);
//
//        return wsdl11;
//    }
//
//    @Bean
//    public XsdSchema calculatorSchema() {
//        return new SimpleXsdSchema(new ClassPathResource("employee.xsd"));
//    }
//
//    // ******** REST CONFIG (WebClient) ********
//
//    @Bean
//    public WebClient employeeWebClient() {
//        return WebClient.builder()
//                .baseUrl("http://localhost:8080/")
//                .build();
//    }

//}


//@Configuration
//@EnableWs
//public class WebClientConfig extends WsConfigurerAdapter {
//
//    // ******** SOAP CONFIG ********
//    @Bean
//    public ServletRegistrationBean<MessageDispatcherServlet> messageServletRegistrationBean(
//            ApplicationContext applicationContext) {
//
//        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
//        servlet.setApplicationContext(applicationContext);
//        servlet.setTransformWsdlLocations(true);
//
//        return new ServletRegistrationBean<>(servlet, "/genws/*");
//    }
//
//    @Bean(name = "gen")
//    public DefaultWsdl11Definition wsdlDefinition(@Qualifier("genSchema") XsdSchema schema) {
//        DefaultWsdl11Definition wsdl11 = new DefaultWsdl11Definition();
//        wsdl11.setPortTypeName("genPort");
//        wsdl11.setLocationUri("/genws");
//        wsdl11.setTargetNamespace("http://ws.intothespring.developerhut.com");
//        wsdl11.setSchema(schema);
//        return wsdl11;
//    }
//
//    @Bean(name = "genSchema")
//    public XsdSchema genSchema() {
//        return new SimpleXsdSchema(new ClassPathResource("employee.xsd"));
//    }
//
//    // ******** REST CONFIG ********
//    @Bean
//    public WebClient employeeWebClient() {
//        return WebClient.builder()
//                .baseUrl("http://localhost:8080/")
//                .build();
//    }
//}
//
//
//
//
//
