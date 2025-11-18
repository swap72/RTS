//package com.example.RTS.WebClientConfig;
//
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.ws.client.core.WebServiceTemplate;
//import org.springframework.ws.transport.http.HttpComponentsMessageSender;
//
//@Configuration
//public class WebServiceConfig {
//
//    @Bean
//    public WebServiceTemplate webServiceTemplate() {
//        WebServiceTemplate webServiceTemplate = new WebServiceTemplate();
//
//        // Optional: Configure the message sender (HTTP client)
//        webServiceTemplate.setMessageSender(new HttpComponentsMessageSender());
//
//        return webServiceTemplate;
//    }
//}

package com.example.RTS.Config;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
//import org.springframework.ws.config.annotation.WsConfigurerAdapter;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

@EnableWs
@Configuration
public class SoapWebServiceConfig {

    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(ApplicationContext context) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(context);
        servlet.setTransformWsdlLocations(true);
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    @Bean(name = "employee")
    public DefaultWsdl11Definition defaultWsdl11Definition(XsdSchema employeeSchema) {
        DefaultWsdl11Definition wsdl11 = new DefaultWsdl11Definition();
        wsdl11.setPortTypeName("EmployeePort");
        wsdl11.setLocationUri("/ws");
        wsdl11.setTargetNamespace("http://ws.intothespring.developerhut.com");
        wsdl11.setSchema(employeeSchema);
        return wsdl11;
    }

    @Bean
    public XsdSchema employeeSchema() {
        return new SimpleXsdSchema(new ClassPathResource("employee.xsd"));
        // Place employee.xsd in src/main/resources/
        // Or src/main/resources/xsd/employee.xsd → use "xsd/employee.xsd"
    }
}
