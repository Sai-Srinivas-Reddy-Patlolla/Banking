package com.bank.account_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.bank.account_service.dto.OrderDto;

import java.util.List;

@FeignClient(name = "order-service")
public interface OrderClient {
    @GetMapping("/v1/orders/account/{accountId}")
    List<OrderDto> getOrders(@PathVariable("accountId") Long accountId);
}
