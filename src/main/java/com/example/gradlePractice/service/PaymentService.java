package com.example.gradlePractice.service;

import com.example.gradlePractice.entity.Payment;
import com.example.gradlePractice.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    @Value("${portone.api-secret}")
    private String apiSecret;

    @Value("${portone.store-id}")
    private String storeId;

    // 결제 검증 및 저장
    public Payment verifyAndSave(String paymentId, String email) {

        // 포트원 API로 결제 정보 조회
        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "PortOne " + apiSecret);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<Map> response = restTemplate.exchange(
                "https://api.portone.io/payments/" + paymentId,
                HttpMethod.GET,
                entity,
                Map.class
        );

        Map<String, Object> paymentData = response.getBody();

        // 결제 정보 DB 저장
        Payment payment = new Payment();
        payment.setPaymentId(paymentId);
        payment.setOrderName((String) paymentData.get("orderName"));
        Map<String, Object> amountMap = (Map<String, Object>) paymentData.get("amount");
        payment.setAmount(((Number) amountMap.get("total")).intValue());
        payment.setStatus((String) paymentData.get("status"));
        payment.setEmail(email);

        return paymentRepository.save(payment);
    }
}