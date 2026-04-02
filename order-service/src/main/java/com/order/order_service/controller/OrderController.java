package com.order.order_service.controller;

import com.order.order_service.dto.OrderDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v1/orders")
public class OrderController {

    @GetMapping("/account/{accountId}")
    public List<OrderDto> getOrders(@PathVariable Long accountId) {
        try {
            Thread.sleep(6000);
            return List.of(
                    new OrderDto(1L, accountId, "Laptop"),
                    new OrderDto(2L, accountId, "Mobile")
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
