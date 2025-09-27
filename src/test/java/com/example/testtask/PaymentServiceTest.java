package com.example.testtask;

import com.example.testtask.domain.member.Member;
import com.example.testtask.domain.order.Order;
import com.example.testtask.domain.order.OrderStatus;
import com.example.testtask.domain.payment.Payment;
import com.example.testtask.domain.payment.PaymentMethod;
import com.example.testtask.domain.payment.PaymentStatus;
import com.example.testtask.service.MemberService;
import com.example.testtask.service.OrderService;
import com.example.testtask.service.PaymentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@Transactional
class PaymentServiceTest {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private MemberService memberService;

    @Test
    void processPaymentCompletesOrder() {
        Member member = memberService.createMember("Carol", "carol@example.com");
        Order order = orderService.createOrder(member.getId(), BigDecimal.valueOf(150.00));

        Payment payment = paymentService.processPayment(order.getId(), BigDecimal.valueOf(150.00), PaymentMethod.CREDIT_CARD);

        assertThat(payment.getId()).isNotNull();
        assertThat(payment.getStatus()).isEqualTo(PaymentStatus.COMPLETED);
        assertThat(payment.getOrder().getStatus()).isEqualTo(OrderStatus.COMPLETED);
    }

    @Test
    void duplicatePaymentThrowsException() {
        Member member = memberService.createMember("Dave", "dave@example.com");
        Order order = orderService.createOrder(member.getId(), BigDecimal.valueOf(50.00));
        paymentService.processPayment(order.getId(), BigDecimal.valueOf(50.00), PaymentMethod.BANK_TRANSFER);

        assertThatThrownBy(() -> paymentService.processPayment(order.getId(), BigDecimal.valueOf(50.00), PaymentMethod.BANK_TRANSFER))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("Order already paid");
    }
}
