package com.evmak.parking.controller;

import com.evmak.parking.entity.Payment;
import com.evmak.parking.repository.PaymentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentRepository paymentRepository;

    public PaymentController(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    // CREATE
    @PostMapping
    public Payment createPayment(@RequestBody Payment payment) {
        return paymentRepository.save(payment);
    }

    // READ ALL
    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Payment getPaymentById(@PathVariable Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    // UPDATE
    @PutMapping("/{id}")
    public Payment updatePayment(@PathVariable Long id, @RequestBody Payment updatedPayment) {
        return paymentRepository.findById(id)
                .map(payment -> {
                    payment.setReference(updatedPayment.getReference());
                    payment.setAmount(updatedPayment.getAmount());
                    payment.setCurrency(updatedPayment.getCurrency());
                    payment.setMethod(updatedPayment.getMethod());
                    payment.setStatus(updatedPayment.getStatus());
                    payment.setSession(updatedPayment.getSession());
                    payment.setCreatedAt(updatedPayment.getCreatedAt());
                    payment.setUpdatedAt(updatedPayment.getUpdatedAt());
                    return paymentRepository.save(payment);
                })
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deletePayment(@PathVariable Long id) {
        if (!paymentRepository.existsById(id)) {
            throw new RuntimeException("Payment not found");
        }
        paymentRepository.deleteById(id);
        return "Payment deleted successfully";
    }
}
