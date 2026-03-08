package com.spring.order_service.controller;

import com.spring.order_service.model.OrderEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/order")
public class OrderController {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @PostMapping("/create")
    public String createOrder() {

        OrderEvent event = new OrderEvent(
                UUID.randomUUID().toString(),
                "ORDER_CREATED"
        );

        kafkaTemplate.send("order-topic", event);

        return "Order Created Successfully";
    }
}
