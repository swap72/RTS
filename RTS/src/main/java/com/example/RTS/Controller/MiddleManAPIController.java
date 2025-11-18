package com.example.RTS.Controller;

import com.example.RTS.Model.Employee;
import com.example.RTS.Repository.EmployeeRepository;
import com.example.RTS.Utilities.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/someurl")
public class MiddleManAPIController {

    private final WebClient webClient;
    private final EmployeeRepository employeeRepository;

    public MiddleManAPIController(WebClient employeeWebClient,
                                  EmployeeRepository employeeRepository) {
        this.webClient = employeeWebClient;
        this.employeeRepository = employeeRepository;
    }

    @PostMapping("/employees")
    public ResponseEntity<String> bridge(@RequestBody Map<String, String> paths) {

        String sourceUrl = paths.get("source");
        String destinationUrl = paths.get("destination");

        System.out.println("SOURCE   : " + sourceUrl);
        System.out.println("DESTINATION : " + destinationUrl);

        try {
            // 1️⃣ Fetch employees from SOURCE REST API
            List<Employee> employees = webClient.get()
                    .uri(sourceUrl)
                    .headers(h -> h.setBasicAuth("dipak", "dipak@123"))
                    .retrieve()
                    .bodyToFlux(Employee.class)
                    .collectList()
                    .block();


            // 2️⃣ Save into DB
            if (employees != null) {
                for (Employee emp : employees) {
                    employeeRepository.save(emp);
                }
            }

            // 3️⃣ Build SOAP request XML
            String soapRequest =
                    """
                            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                                              xmlns:tns="http://ws.intothespring.developerhut.com">
                                <soapenv:Header/>
                                <soapenv:Body>
                                    <tns:getRequest/>
                                </soapenv:Body>
                            </soapenv:Envelope>
                            """;

            // 4️⃣ Call DESTINATION SOAP API
            // ⭐ Generate JWT Token
            String jwtToken = JwtUtil.generateToken();

            // ⭐ Call DESTINATION SOAP API with JWT
            String soapResponse = webClient.post()
                    .uri(destinationUrl)
                    .header("Content-Type", "text/xml;charset=UTF-8")
                    .header("Authorization", "Bearer " + jwtToken)   // JWT added here
                    .bodyValue(soapRequest)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();


            // 5️⃣ Return SOAP response to client
            return ResponseEntity.ok()
                    .header("Content-Type", "text/xml")
                    .body(soapResponse);

        } catch (Exception e) {
            System.err.println("Error in middleMan call: " + e.getMessage());
            return ResponseEntity.status(500).body("<error>" + e.getMessage() + "</error>");
        }
    }
}


//import com.example.RTS.Model.Employee;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.reactive.function.client.WebClient;
//import java.util.Collections;
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/someurl")
//public class MiddleManAPIController {
//
//    private final WebClient webClient;
/// /
/// /    @Autowired
/// /    private MiddleManAPIService service;
//
//    public MiddleManAPIController(WebClient employeeWebClient) {
//        this.webClient = employeeWebClient;
//    }
//
//    @PostMapping("/employees")
//    public List<Employee> getAllEmployees(@RequestBody Map<String,String> paths ) {
//
//
//        System.out.println("Fetching employees via WebClient (non-blocking)...");
//
//
//        String sourceUrl=paths.get("source");
//        String destinationUrl=paths.get("destination");
//
//        System.out.println(sourceUrl);
//
/// /        String url = "http://localhost:8080/someurl/employees";
//
//        try {
//            List<Employee> employees =  webClient.get()
//                    .uri(sourceUrl)
//                    .retrieve()
//                    .bodyToFlux(Employee.class)           // Flux<Employee> (non-blocking stream)
//                    .collectList()                        // → Mono<List<Employee>>
//                    .block();
//
//            // Block for sync response
//
//            //service.storeEmployee(employees);
//
//            return employees;
//
//        } catch (Exception e) {
//            System.err.println("Error fetching employees: " + e.getMessage());
//            return Collections.emptyList();
//        }
//    }
//}


//import org.springframework.beans.factory.annotation.Autowired;
//import reactor.core.publisher.Mono;
//package com.example.RTS.Controller;
//import com.example.RTS.Model.Employee;
//import com.example.RTS.Model.FilteredEmployee;
//import com.example.RTS.Service.MiddleManAPIService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//import java.util.*;
//
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.client.RestTemplate;
//import org.springframework.web.reactive.function.client.WebClient;
//import org.springframework.ws.client.core.WebServiceTemplate;
//import org.springframework.ws.soap.client.core.SoapActionCallback;
//
//import javax.xml.transform.stream.StreamResult;
//import java.io.StringWriter;
//import java.math.BigDecimal;
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//import com.example.RTS.Service.MiddleManAPIService;
//import com.example.RTS.Model.Employee;
//import com.example.RTS.Model.FilteredEmployee;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.ws.client.core.WebServiceTemplate;
//import org.springframework.ws.soap.client.core.SoapActionCallback;
//
//import javax.xml.bind.JAXBContext;
//import javax.xml.bind.Marshaller;
//import java.io.StringWriter;
//import java.math.BigDecimal;
//import java.util.Collections;
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//@RestController
//@RequestMapping("/someurl")
//public class MiddleManAPIController {
//
//    private final WebClient webClient;
//
//    @Autowired
//    private MiddleManAPIService service;
//
//    @Autowired
//    private WebServiceTemplate webServiceTemplate;
//
//    public MiddleManAPIController(WebClient employeeWebClient) {
//        this.webClient = employeeWebClient;
//    }
//
//    @PostMapping("/employees")
//    public void getAllEmployees(@RequestBody Map<String, String> paths) {
//
//        // yaha pe return type List<FilteredEmployee> tha.
//
//
//        System.out.println("Fetching employees via WebClient (non-blocking)...");
//
//        String sourceUrl = paths.get("source");
//        String destinationUrl = paths.get("destination");
//
//        System.out.println("Source URL: " + sourceUrl);
//        System.out.println("Destination URL (SOAP API): " + destinationUrl);
//
//        try {
//            // Fetch employees from the source URL
//            List<Employee> employees = webClient.get()
//                    .uri(sourceUrl)
//                    .retrieve()
//                    .bodyToFlux(Employee.class)  // Flux<Employee> (non-blocking stream)
//                    .collectList()  // → Mono<List<Employee>>
//                    .block();
//
//            // Filter the employees to only include the necessary fields
//            List<FilteredEmployee> filteredEmployees = employees.stream()
//                    .map(emp -> {
//                        FilteredEmployee filteredEmployee = new FilteredEmployee();
//                        filteredEmployee.setEmpid(Math.toIntExact(emp.getEmpid()));
//                        filteredEmployee.setEname(emp.getEname());
//                        filteredEmployee.setSalary(BigDecimal.valueOf(emp.getSalary()));
//                        filteredEmployee.setPosition(emp.getPosition());
//                        return filteredEmployee;
//                    })
//                    .collect(Collectors.toList());
//
//            // Send this list to the SOAP API at the destination URL
//            sendEmployeesToSoapApi(destinationUrl, filteredEmployees);
//
////            return filteredEmployees;
//
//        } catch (Exception e) {
//            System.err.println("Error fetching employees: " + e.getMessage());
////            return Collections.emptyList();
//        }
//    }
//
//    private void sendEmployeesToSoapApi(String destinationUrl, List<FilteredEmployee> employees) {
//        try {
//            // Create JAXB context for the FilteredEmployee class
//            JAXBContext jaxbContext = JAXBContext.newInstance(FilteredEmployee.class);
//
//            // Create a StringWriter to hold the marshalled XML
//            StringWriter writer = new StringWriter();
//
//            // Create the marshaller
//            Marshaller marshaller = jaxbContext.createMarshaller();
//
//            // Marshal the list of employees into XML format
//            for (FilteredEmployee employee : employees) {
//                marshaller.marshal(employee, writer);
//            }
//
//            // Get the XML string
//            String soapRequestXml = writer.toString();
//
//            // Send SOAP request using WebServiceTemplate
//            webServiceTemplate.marshalSendAndReceive(destinationUrl, soapRequestXml, new SoapActionCallback("http://ws.intothespring.developerhut.com/submitEmployees"));
//
//            System.out.println("SOAP request sent successfully.");
//
//        } catch (Exception e) {
//            System.err.println("Error sending SOAP request: " + e.getMessage());
//        }
//    }
//}
//
//
//


// src/main/java/com/example/RTS/Controller/MiddleManAPIController.java

//import com.example.RTS.Service.MiddleManAPIService;


//@RestController
//@RequestMapping("/someurl")
//public class MiddleManAPIController {
//
//    private final RestTemplate restTemplate;
//
//    // Constructor injection (better than creating inside method)
//    public MiddleManAPIController(RestTemplate restTemplate) {
//        this.restTemplate = restTemplate;
//    }
//
//    @GetMapping("/employees")
//    public List<Employee> getAllEmployees() {
//        String url = "http://localhost:8081/employees";
//        System.out.println("line 25 ");
//
//        try {
//            // Correct: Get array first
//            Employee[] employeeArray = restTemplate.getForObject(url, Employee[].class);
//
//            // Convert array to List (safe null check)
//            return employeeArray != null ? Arrays.asList(employeeArray) : Collections.emptyList();
//
//
//
//        } catch (Exception e) {
//            // Log error (in real app, use @Slf4j or logger)
//            System.err.println("Error fetching employees: " + e.getMessage());
//            return Collections.emptyList();
//        }
//    }
//}