package com.propeers.prompt.controller;

import com.propeers.prompt.config.OrderTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/promptstuffing")
public class PromptStuffingController {

    private final ChatClient chatClient;
    private final OrderTools orderTools;

    @Value("classpath:/prompts/volt-bot-system-prompt.st")
    private Resource systemPromptResource;

    @Value("classpath:/docs/retail-context.txt")
    private Resource retailContextResource;

    public PromptStuffingController(ChatClient.Builder chatClientBuilder, OrderTools orderTools) {
        this.orderTools = orderTools;
        this.chatClient = chatClientBuilder.build();
    }

    @GetMapping("/chat")
    public String chat(@RequestParam("message") String message,
            @RequestParam(value = "name", defaultValue = "Valued Customer") String name) {
        return chatClient.prompt()
                .system(s -> s.text(systemPromptResource)
                        .params(Map.of(
                                "customerName", name,
                                "context", retailContextResource)))
                .user(message)
                .tools(orderTools)
                .call()
                .content();
    }
}
