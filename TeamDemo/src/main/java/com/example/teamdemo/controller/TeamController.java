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
    public void harish() {
        System.out.println("harish is patient.");
    }
    // Member 4: Add the billing endpoint here.

    // Member 5: Add the billing endpoint here.
}
