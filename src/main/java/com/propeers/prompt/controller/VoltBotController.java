package com.propeers.prompt.controller;

import com.propeers.prompt.config.OrderTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/voltbot")
public class VoltBotController {

    private final ChatClient chatClient;
    private final OrderTools orderTools;

    public VoltBotController(ChatClient.Builder chatClientBuilder, OrderTools orderTools) {
        this.orderTools = orderTools;
        this.chatClient = chatClientBuilder
                .defaultSystem("You are VoltBot, a helpful retail assistant for VoltRetail. " +
                        "You have access to a tool 'check_order_status'. " +
                        "If a user provides an order ID, call the tool. Always be polite and professional.")
                .build();
    }

    @GetMapping("/chat")
    public String chat(@RequestParam("message") String message) {
        return chatClient.prompt()
                .user(message)
                .tools(orderTools)
                .call()
                .content();
    }
}
