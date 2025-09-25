package com.example.BeanScopeDemo.controller;

import com.example.BeanScopeDemo.entity.Employee;
import com.example.BeanScopeDemo.entity.User;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api")
@Scope("session")
public class EmployeeController {
    @Autowired
    User user;
    public EmployeeController(){
        System.out.println("EmployeeController initialized");
    }

    @PostConstruct
    public void init(){
        System.out.println("EmployeeController object Hashcode: " + this.hashCode()+
                " User object Hashcode: " + user.hashCode());
    }

    @GetMapping(path = "/fetchUser")
    public ResponseEntity<String> getUserDetails() {
        System.out.println("Fetch user api");
        return ResponseEntity.status(HttpStatus.OK).body("OK");
    }

    @GetMapping(path = "/logout")
    public ResponseEntity<String> logout(HttpServletRequest request) {
        System.out.println("Fetch user api");
        request.getSession().invalidate();
        return ResponseEntity.status(HttpStatus.OK).body("OK");
    }

}
