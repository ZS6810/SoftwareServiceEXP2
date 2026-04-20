package com.teach.softwareserviceexp2.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "t_user") // 这里的表名必须和 Proxy 中配置的逻辑表名一致
public class User {
    @Id
    private Integer userId; // 分片键
    private String username;

    // JPA 要求必须有无参构造函数
    public User() {}

    public User(Integer userId, String username) {
        this.userId = userId;
        this.username = username;
    }

    // Getters and Setters
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
}
