//package com.example.RTS.Controller;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.example.RTS.Model.ApiRequest;
//import com.example.RTS.Service.MiddlemanService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//
//@RestController
//@RequestMapping("/api/middleman")
//public class ApiController {
//
//    private final MiddlemanService middlemanService;
//
//    @Autowired
//    public ApiController(MiddlemanService middlemanService) {
//        this.middlemanService = middlemanService;
//    }
//
//    @PostMapping("/process")
//    public String processRequest(@RequestBody ApiRequest apiRequest) {
//        // Trigger the service to process the API data
//        middlemanService.processApis(apiRequest);
//        return "Processing Complete!";
//    }
//}
//
//
//
////@RestController
////public class Controller {
////    @GetMapping("/greet")
////    public String greet(){
////        return "How are you ?";
////    }
////}
