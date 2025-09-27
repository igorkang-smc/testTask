package com.example.testtask.service;

import com.example.testtask.domain.member.Member;
import com.example.testtask.domain.order.Order;
import com.example.testtask.domain.order.OrderStatus;
import com.example.testtask.repository.MemberRepository;
import com.example.testtask.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class OrderService {

    private final OrderRepository orderRepository;
    private final MemberRepository memberRepository;

    public OrderService(OrderRepository orderRepository, MemberRepository memberRepository) {
        this.orderRepository = orderRepository;
        this.memberRepository = memberRepository;
    }

    @Transactional
    public Order createOrder(Long memberId, BigDecimal totalAmount) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("Member not found: " + memberId));
        Order order = new Order(member, totalAmount);
        order.setStatus(OrderStatus.CREATED);
        return orderRepository.save(order);
    }

    public Order getOrder(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));
    }

    public List<Order> getOrdersForMember(Long memberId) {
        return orderRepository.findAllByMemberId(memberId);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
