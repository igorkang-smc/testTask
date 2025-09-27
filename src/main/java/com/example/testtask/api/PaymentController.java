package com.example.testtask.api;

import com.example.testtask.api.dto.PaymentRequest;
import com.example.testtask.api.dto.PaymentResponse;
import com.example.testtask.domain.payment.Payment;
import com.example.testtask.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PaymentResponse processPayment(@Valid @RequestBody PaymentRequest request) {
        Payment payment = paymentService.processPayment(request.getOrderId(), request.getAmount(), request.getMethod());
        return new PaymentResponse(payment);
    }

    @GetMapping("/{id}")
    public PaymentResponse getPayment(@PathVariable Long id) {
        return new PaymentResponse(paymentService.getPayment(id));
    }
}
