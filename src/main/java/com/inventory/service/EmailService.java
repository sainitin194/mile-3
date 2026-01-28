package com.inventory.service;

public interface EmailService {
    void sendUserCreationEmail(String toEmail, String role, String tempPassword);
    void sendLowStockAlert(String productName, String sku, int currentQuantity);
}