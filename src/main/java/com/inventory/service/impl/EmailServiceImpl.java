package com.inventory.service.impl;

import com.inventory.service.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {
    
    private static final Logger logger = LoggerFactory.getLogger(EmailServiceImpl.class);
    
    private final JavaMailSender mailSender;
    
    @Value("${app.email.from:inventory@company.com}")
    private String fromEmail;
    
    @Value("${spring.mail.username}")
    private String username;
    
    public EmailServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }
    
    @Override
    public void sendUserCreationEmail(String toEmail, String role, String tempPassword) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject("Welcome to Inventory Management System - Account Created");
            
            String emailBody = String.format("""
                Dear User,
                
                Your account has been created successfully in the Inventory Management System.
                
                Account Details:
                - Email: %s
                - Role: %s
                - Temporary Password: %s
                
                Login Instructions:
                1. Go to the login page
                2. Use your email and temporary password
                3. You will be prompted to change your password on first login
                
                For security reasons, please change your password immediately after login.
                
                Best regards,
                Inventory Management Team
                """, toEmail, role, tempPassword);
            
            message.setText(emailBody);
            
            mailSender.send(message);
            logger.info("User creation email sent successfully to: {}", toEmail);
            
        } catch (Exception e) {
            logger.error("Failed to send user creation email to {}: {}", toEmail, e.getMessage(), e);
            // Don't throw exception - email failure shouldn't fail user creation
        }
    }
    
    @Override
    public void sendLowStockAlert(String productName, String sku, int currentQuantity) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo("admin@company.com"); // Should be configurable or fetched from users with ADMIN role
            message.setSubject("🚨 LOW STOCK ALERT: " + productName);
            
            String emailBody = String.format("""
                URGENT: LOW STOCK ALERT
                
                Product Details:
                - Product Name: %s
                - SKU: %s
                - Current Quantity: %d
                - Threshold: 10 units
                
                Action Required: Please restock this product immediately to avoid stockout.
                
                This is an automated alert from the Inventory Management System.
                
                Best regards,
                Inventory Management System
                """, productName, sku, currentQuantity);
            
            message.setText(emailBody);
            
            mailSender.send(message);
            logger.info("Low stock alert email sent for product: {} (SKU: {})", productName, sku);
            
        } catch (Exception e) {
            logger.error("Failed to send low stock alert for product {}: {}", productName, e.getMessage(), e);
            // Don't throw exception - continue with normal operation
        }
    }
}