package com.propeers.prompt.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/advisors")
public class AdvisorsShowcaseController {

        private final ChatClient chatClient;
        private final ChatMemory chatMemory;
        private final VectorStore vectorStore;

        public AdvisorsShowcaseController(ChatClient.Builder chatClientBuilder,
                        ChatMemory chatMemory,
                        VectorStore vectorStore) {
                this.chatMemory = chatMemory;
                this.vectorStore = vectorStore;
                this.chatClient = chatClientBuilder.build();
        }

        @GetMapping("/memory")
        public String memory(@RequestParam("message") String message) {
                return chatClient.prompt()
                                .advisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                                .user(message)
                                .call()
                                .content();
        }

        @GetMapping("/qa")
        public String qa(@RequestParam("question") String question) {
                return chatClient.prompt()
                                .advisors(RetrievalAugmentationAdvisor.builder()
                                                .documentRetriever(VectorStoreDocumentRetriever.builder()
                                                                .vectorStore(vectorStore)
                                                                .build())
                                                .build())
                                .user(question)
                                .call()
                                .content();
        }

        @GetMapping("/safe")
        public String safe(@RequestParam("message") String message) {
                return chatClient.prompt()
                                .advisors(SafeGuardAdvisor.builder()
                                                .sensitiveWords(List.of("kill", "bomb", "destroy"))
                                                .build())
                                .user(message)
                                .call()
                                .content();
        }

        @GetMapping("/log")
        public String log(@RequestParam("message") String message) {
                return chatClient.prompt()
                                .advisors(new SimpleLoggerAdvisor())
                                .user(message)
                                .call()
                                .content();
        }

        @GetMapping("/custom")
        public String custom(@RequestParam("message") String message) {
                return chatClient.prompt()
                                .advisors(new CustomTimeAdvisor())
                                .user(message)
                                .call()
                                .content();
        }

        @GetMapping("/all")
        public String allAdvisors(@RequestParam("message") String message) {
                return chatClient.prompt()
                                .advisors(
                                                new SimpleLoggerAdvisor(),
                                                SafeGuardAdvisor.builder().sensitiveWords(List.of("kill")).build(),
                                                MessageChatMemoryAdvisor.builder(chatMemory).build(),
                                                RetrievalAugmentationAdvisor.builder()
                                                                .documentRetriever(VectorStoreDocumentRetriever
                                                                                .builder()
                                                                                .vectorStore(vectorStore)
                                                                                .build())
                                                                .build(),
                                                new CustomTimeAdvisor())
                                .user(message)
                                .call()
                                .content();
        }

        private static class CustomTimeAdvisor implements CallAdvisor {
                @Override
                public String getName() {
                        return "CustomTimeAdvisor";
                }

                @Override
                public ChatClientResponse adviseCall(
                                ChatClientRequest request,
                                CallAdvisorChain chain) {
                        long start = System.currentTimeMillis();
                        ChatClientResponse response = chain.nextCall(request);
                        long end = System.currentTimeMillis();
                        System.out.println("AI Response took: " + (end - start) + "ms");
                        return response;
                }

                @Override
                public int getOrder() {
                        return 0;
                }
        }
}
