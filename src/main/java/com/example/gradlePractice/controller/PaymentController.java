package com.example.gradlePractice.controller;

import com.example.gradlePractice.entity.Payment;
import com.example.gradlePractice.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/payment")
@CrossOrigin(origins = "http://localhost:3000")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/verify")
    public Payment verifyPayment(@RequestBody Map<String, String> request) {
        String paymentId = request.get("paymentId");
        String email = request.get("email");
        return paymentService.verifyAndSave(paymentId, email);
    }
}