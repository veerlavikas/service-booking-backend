package com.example.auth.controller;

import com.example.auth.service.PaymentService;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin(origins = "*")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/create/{orderId}")
    public Map<String, String> createPayment(@PathVariable Long orderId,
                                             @RequestParam double amount) {
        String url = paymentService.createRazorpayCheckout(orderId, amount);
        return Map.of("checkoutUrl", url);
    }
    @PostMapping("/confirm")
    public void confirmPayment(@RequestBody Map<String, Long> body) {
        Long orderId = body.get("orderId");
        paymentService.confirmPayment(orderId);
    }


}
