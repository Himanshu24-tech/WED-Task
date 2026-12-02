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
    }//member 1 method

    // Member 2: Add the doctor endpoint here.
     public void kalyan() {
        System.out.println("kalyan is Department table");
    }
    

    // Member 4: Add the billing endpoint here.

    // Member 5: Add the billing endpoint here.
    public void purva(){
        System.out.println("Purva is Billing Specialist.");
    }
}
