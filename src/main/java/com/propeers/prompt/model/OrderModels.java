package com.propeers.prompt.model;

public class OrderModels {
    public record OrderRequest(String orderId) {
    }

    public record OrderResponse(String status, String location, String eta) {
    }
}
