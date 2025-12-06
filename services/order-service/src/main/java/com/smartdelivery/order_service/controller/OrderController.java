package com.smartdelivery.order_service.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @GetMapping("/test")
    public String test() {
        return "Order service çalışıyor!";
    }
}