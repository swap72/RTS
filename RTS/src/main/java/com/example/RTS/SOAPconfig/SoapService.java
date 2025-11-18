//package com.example.RTS.SOAPconfig;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.ws.client.core.WebServiceTemplate;
//import org.springframework.ws.soap.client.SoapFaultClientException;
//
//@Service
//public class SoapService {
//
//    private final WebServiceTemplate webServiceTemplate;
//
//    @Autowired
//    public SoapService(WebServiceTemplate webServiceTemplate) {
//        this.webServiceTemplate = webServiceTemplate;
//    }
//
//    public void callCreateTableApi(String empId, String empName, String salary, String position) {
//        // Map the fields to the SOAP request
//        CreateTableRequest request = new CreateTableRequest();
//        request.setEmpid(empId);    // Set Empid
//        request.setEname(empName);  // Set Ename
//        request.setSalary(salary); // Set Salary
//        request.setPosition(position); // Set Position
//
//        try {
//            // Send SOAP request to the destination API URL
//            String soapDestinationUrl = "https://destination-soap-api.com/endpoint";
//            webServiceTemplate.marshalSendAndReceive(soapDestinationUrl, request);
//        } catch (SoapFaultClientException e) {
//            throw new RuntimeException("SOAP API call failed", e);
//        }
//    }
//}
