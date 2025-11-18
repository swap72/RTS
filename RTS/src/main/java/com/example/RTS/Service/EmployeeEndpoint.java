package com.example.RTS.Service;


import com.developerhut.intothespring.ws.GetResponse;
import com.example.RTS.Model.Employee;
import com.example.RTS.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.math.BigDecimal;
import java.util.List;


//@Endpoint
//public class EmployeeEndpoint{
//
//    private static final String NAMESPACE = "http://ws.intothespring.developerhut.com";
//
//    @Autowired
//    private EmployeeRepository employeeRepository;
//
//    @PayloadRoot(namespace = NAMESPACE, localPart = "getRequest")
//    @ResponsePayload
//    public GetResponse getEmployees() {
//
//        List<Employee> dbEmployees = employeeRepository.findAll();
//        GetResponse response = new GetResponse();
//
//        for (Employee e : dbEmployees) {
//            Employee emp = new Employee();
//            emp.setEmpid(e.getEmpid());
//            emp.setEname(e.getEname());
//            emp.setSalary(e.getSalary());
//            emp.setPosition(e.getPosition());
//
//            response.getEmployees().add(emp);
//        }
//
//        return response;
//    }
//}


import com.developerhut.intothespring.ws.GetResponse;
import com.example.RTS.Model.Employee;            // DB entity
import com.example.RTS.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.List;

@Endpoint
public class EmployeeEndpoint {

    private static final String NAMESPACE = "http://ws.intothespring.developerhut.com";

    @Autowired
    private EmployeeRepository employeeRepository;

    @PayloadRoot(namespace = NAMESPACE, localPart = "getRequest")
    @ResponsePayload
    public GetResponse getEmployees() {

        List<Employee> dbEmployees = employeeRepository.findAll();
        GetResponse response = new GetResponse();

        for (Employee db : dbEmployees) {

            // SOAP EMPLOYEE CLASS
            com.developerhut.intothespring.ws.Employee soapEmp =
                    new com.developerhut.intothespring.ws.Employee();

            soapEmp.setEmpid(Math.toIntExact(db.getEmpid()));
            soapEmp.setEname(db.getEname());
            soapEmp.setSalary(BigDecimal.valueOf(db.getSalary()));
            soapEmp.setPosition(db.getPosition());

            response.getEmployees().add(soapEmp);
        }

        return response;
    }
}
