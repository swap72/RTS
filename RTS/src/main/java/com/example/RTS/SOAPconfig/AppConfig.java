//package com.example.RTS.SOAPconfig;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.ws.client.core.WebServiceTemplate;
//import org.springframework.oxm.jaxb.Jaxb2Marshaller;
//
//@Configuration
//public class AppConfig {
//
//    @Bean
//    public WebServiceTemplate webServiceTemplate() {
//        WebServiceTemplate webServiceTemplate = new WebServiceTemplate();
//        webServiceTemplate.setMarshaller(jaxb2Marshaller());
//        webServiceTemplate.setUnmarshaller(jaxb2Marshaller());
//        return webServiceTemplate;
//    }
//
//    @Bean
//    public Jaxb2Marshaller jaxb2Marshaller() {
//        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
//        marshaller.setContextPath("com.example.RTS.SOAPconfig");  // Set this to the correct package where your SOAP request classes are located
//        return marshaller;
//    }
//}
