package com.example.teamdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TeamController {

    @GetMapping("/")
    public String home() {
        return "Welcome to Team Demo Application";
    }

    public void himanshu() {
        System.out.println("Himanshu is Physician.");
    }


    // Member 2: Add the doctor endpoint here.
    // Your method

    public void Harshada() {
        System.out.println("Harshada is Nurse.");
    }

}

    // Member 5: Add the billing endpoint here.

