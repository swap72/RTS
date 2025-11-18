//package com.example.RTS.Service;
//
//import com.example.RTS.SOAPconfig.SoapService;
//import com.example.RTS.Model.ApiRequest;
//import com.example.RTS.Model.ApiData;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
//
//
//import com.example.RTS.SOAPconfig.SoapService;
//import com.example.RTS.Model.ApiRequest;
//import com.example.RTS.Model.ApiData;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
////@Service
//public class MiddlemanService {
//
//    private final RestTemplate restTemplate;
//    private final SoapService soapService;
//
//   // @Autowired
//    public MiddlemanService(RestTemplate restTemplate, SoapService soapService) {
//        this.restTemplate = restTemplate;
//        this.soapService = soapService;
//    }
//
//    public void processApis(ApiRequest apiRequest) {
//        // Step 1: Call the Source API to fetch the data
//        String sourceApiUrl = apiRequest.getSource();
//        ApiData apiData = restTemplate.getForObject(sourceApiUrl, ApiData.class);
//
//        if (apiData != null) {
//            // Step 2: Extract the required fields from the source API response
//            String empId = apiData.getEmpid();
//            String empName = apiData.getEname();
//            String salary = apiData.getSalary();
//            String position = apiData.getPosition();
//
//            // Step 3: Call the Destination SOAP API with the extracted fields
//            soapService.callCreateTableApi(empId, empName, salary, position);
//        } else {
//            // Handle error if no data is returned from the source API
//            throw new RuntimeException("Failed to fetch data from the source API.");
//        }
//    }
//}
//
//
//
////@Service
////public class MiddlemanService {
////
////    private final RestTemplate restTemplate;
////    private final SoapService soapService;
////
////    @Autowired
////    public MiddlemanService(RestTemplate restTemplate, SoapService soapService) {
////        this.restTemplate = restTemplate;
////        this.soapService = soapService;
////    }
////
////    public void processApis(ApiRequest apiRequest) {
////        // Step 1: Call the Source API to fetch the data
////        String sourceApiUrl = apiRequest.getSource();
////        ApiData apiData = restTemplate.getForObject(sourceApiUrl, ApiData.class);
////
////        if (apiData != null) {
////            // Step 2: Extract the required fields from the source API response
////            String empId = apiData.getEmpid();
////            String empName = apiData.getEname();
////            String salary = apiData.getSalary();
////            String position = apiData.getPosition();
////
////            // Step 3: Call the Destination SOAP API with the extracted fields
////            soapService.callCreateTableApi(empId, empName, salary, position);
////        } else {
////            // Handle error if no data is returned from the source API
////            throw new RuntimeException("Failed to fetch data from the source API.");
////        }
////    }
////}
