package com.bank.account_service.controller;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RefreshScope
@RestController
public class ConfigTestController {

    @Value("${custom.message}")
    private String message;

    @GetMapping("/config-test")
    public String test() {
        return message;
    }

//    @PostConstruct
//    public void init() {
//        System.out.println("Loaded message: " + message);
//    }
}
