package com.example.testtask.service;

import com.example.testtask.domain.order.Order;
import com.example.testtask.domain.order.OrderStatus;
import com.example.testtask.domain.payment.Payment;
import com.example.testtask.domain.payment.PaymentMethod;
import com.example.testtask.domain.payment.PaymentStatus;
import com.example.testtask.repository.OrderRepository;
import com.example.testtask.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@Transactional(readOnly = true)
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    public PaymentService(PaymentRepository paymentRepository, OrderRepository orderRepository) {
        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public Payment processPayment(Long orderId, BigDecimal amount, PaymentMethod method) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderId));

        paymentRepository.findByOrderId(orderId).ifPresent(existing -> {
            throw new IllegalStateException("Order already paid: " + orderId);
        });

        if (amount.compareTo(order.getTotalAmount()) != 0) {
            throw new IllegalArgumentException("Payment amount does not match order total");
        }

        Payment payment = new Payment(order, amount, method);
        payment.setStatus(PaymentStatus.COMPLETED);
        order.setStatus(OrderStatus.COMPLETED);
        order.setPayment(payment);
        Payment saved = paymentRepository.save(payment);
        orderRepository.save(order);
        return saved;
    }

    public Payment getPayment(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Payment not found: " + id));
    }
}
