package com.example.testtask.api;

import com.example.testtask.api.dto.OrderRequest;
import com.example.testtask.api.dto.OrderResponse;
import com.example.testtask.domain.order.Order;
import com.example.testtask.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse createOrder(@Valid @RequestBody OrderRequest request) {
        Order order = orderService.createOrder(request.getMemberId(), request.getTotalAmount());
        return new OrderResponse(order);
    }

    @GetMapping("/{id}")
    public OrderResponse getOrder(@PathVariable Long id) {
        return new OrderResponse(orderService.getOrder(id));
    }

    @GetMapping
    public List<OrderResponse> getOrders(@RequestParam(value = "memberId", required = false) Long memberId) {
        List<Order> orders = memberId != null ? orderService.getOrdersForMember(memberId) : orderService.getAllOrders();
        return orders.stream().map(OrderResponse::new).toList();
    }
}
