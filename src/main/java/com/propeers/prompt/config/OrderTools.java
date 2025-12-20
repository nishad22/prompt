package com.propeers.prompt.config;

import com.propeers.prompt.model.OrderModels;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class OrderTools {
    @Tool(name = "check_order_status", description = "Check the status of a retail order given an order ID")
    public OrderModels.OrderResponse checkOrderStatus(OrderModels.OrderRequest request) {
        System.out.println("Checking status for order: " + request.orderId());
        return new OrderModels.OrderResponse("Shipped", "Chicago Hub", "2025-12-21");
    }
}
