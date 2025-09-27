package com.example.testtask;

import com.example.testtask.domain.member.Member;
import com.example.testtask.domain.order.Order;
import com.example.testtask.domain.order.OrderStatus;
import com.example.testtask.service.MemberService;
import com.example.testtask.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class OrderServiceTest {

    @Autowired
    private OrderService orderService;

    @Autowired
    private MemberService memberService;

    @Test
    void createOrderForMember() {
        Member member = memberService.createMember("Bob", "bob@example.com");

        Order order = orderService.createOrder(member.getId(), BigDecimal.valueOf(100.00));

        assertThat(order.getId()).isNotNull();
        assertThat(order.getStatus()).isEqualTo(OrderStatus.CREATED);
        assertThat(orderService.getOrder(order.getId()).getMember().getId()).isEqualTo(member.getId());
    }
}
