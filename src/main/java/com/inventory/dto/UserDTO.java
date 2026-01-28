package com.inventory.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class UserDTO {
    
    public static class CreateUserRequest {
        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        private String email;
        
        private String firstName;
        private String lastName;
        
        @NotNull(message = "Role is required")
        private String role;
        
        // Getters and Setters
        public String getEmail() {
            return email;
        }
        
        public void setEmail(String email) {
            this.email = email;
        }
        
        public String getFirstName() {
            return firstName;
        }
        
        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }
        
        public String getLastName() {
            return lastName;
        }
        
        public void setLastName(String lastName) {
            this.lastName = lastName;
        }
        
        public String getRole() {
            return role;
        }
        
        public void setRole(String role) {
            this.role = role;
        }
    }
    
    public static class UserResponse {
        private Long id;
        private String email;
        private String firstName;
        private String lastName;
        private String role;
        private String status;
        private LocalDateTime createdAt;
        private LocalDateTime lastLogin;
        private boolean isDeleted;
        
        // Getters and Setters
        public Long getId() {
            return id;
        }
        
        public void setId(Long id) {
            this.id = id;
        }
        
        public String getEmail() {
            return email;
        }
        
        public void setEmail(String email) {
            this.email = email;
        }
        
        public String getFirstName() {
            return firstName;
        }
        
        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }
        
        public String getLastName() {
            return lastName;
        }
        
        public void setLastName(String lastName) {
            this.lastName = lastName;
        }
        
        public String getRole() {
            return role;
        }
        
        public void setRole(String role) {
            this.role = role;
        }
        
        public String getStatus() {
            return status;
        }
        
        public void setStatus(String status) {
            this.status = status;
        }
        
        public LocalDateTime getCreatedAt() {
            return createdAt;
        }
        
        public void setCreatedAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
        }
        
        public LocalDateTime getLastLogin() {
            return lastLogin;
        }
        
        public void setLastLogin(LocalDateTime lastLogin) {
            this.lastLogin = lastLogin;
        }
        
        public boolean isDeleted() {
            return isDeleted;
        }
        
        public void setDeleted(boolean deleted) {
            isDeleted = deleted;
        }
    }
    
    public static class UserSummary {
        private long totalAdmins;
        private long totalEmployees;
        private long totalActiveUsers;
        private long totalDeletedUsers;
        
        // Getters and Setters
        public long getTotalAdmins() {
            return totalAdmins;
        }
        
        public void setTotalAdmins(long totalAdmins) {
            this.totalAdmins = totalAdmins;
        }
        
        public long getTotalEmployees() {
            return totalEmployees;
        }
        
        public void setTotalEmployees(long totalEmployees) {
            this.totalEmployees = totalEmployees;
        }
        
        public long getTotalActiveUsers() {
            return totalActiveUsers;
        }
        
        public void setTotalActiveUsers(long totalActiveUsers) {
            this.totalActiveUsers = totalActiveUsers;
        }
        
        public long getTotalDeletedUsers() {
            return totalDeletedUsers;
        }
        
        public void setTotalDeletedUsers(long totalDeletedUsers) {
            this.totalDeletedUsers = totalDeletedUsers;
        }
    }
}