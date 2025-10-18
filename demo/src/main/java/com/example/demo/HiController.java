package com.example.demo;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.List;
import java.util.ArrayList;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HiController {
    List<Employee> emps = new ArrayList<>();

    public HiController()  {
       
        this.emps.add(new Employee("Yash", 25000));
        this.emps.add(new Employee("Shailesh", 23000));
    }

    @GetMapping("/employees")
    public List<Employee> getEmps() {


        return this.emps;

    }


    @PostMapping("/employees")
    public List<Employee> addEmp() {


        emps.add(new Employee("New Employee", 30000));

        return emps;

    }

    @GetMapping("/hi")
    public String sayHi() {
        return "Hi from Spring Boot....!!!";
    }

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello from Spring Boot!";
    }

    @PostMapping("/add")
    public String getAdd() {
        return "Hello From Add";
    }

    @PutMapping("/add")
    public String getSub() {
        return "Hello From Add";
    }

    @DeleteMapping("/add")
    public String getDivision() {
        return "Hello From Add";
    }
}