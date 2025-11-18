package com.example.RTS.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Employee  {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "empid")
        private Long empid;

        @Column(name = "ename", nullable = false)
        private String ename;

        @Column(name = "salary", nullable = false)
        private Double salary;

        @Column(name = "doj", nullable = false)
        private Date doj;

        @Column(name = "position", nullable = false)
        private String position;

        @Column(name = "gender", nullable = false)
        private String gender;

        @Column(name = "maritalstatus", nullable = false)
        private String maritalStatus;

        // Getters and Setters
}
