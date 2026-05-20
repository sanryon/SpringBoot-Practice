package com.example.gradlePractice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.gradlePractice.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

}
