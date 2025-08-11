package com.example.diary.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
@Table(name = "user")
@DynamicInsert
@DynamicUpdate
@EntityListeners(AuditingEntityListener.class)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String userId;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false, unique = true)
    private String nickname;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "delete_yn", nullable = false)
    private int deleteYn; // 0: 사용, 1: 삭제

    // All-args constructor for creating new User objects, excluding auto-generated fields
    public User(String userId, String password, String nickname, int deleteYn) {
        this.userId = userId;
        this.password = password;
        this.nickname = nickname;
        this.deleteYn = deleteYn;
    }

    // Method to perform soft deletion
    public void softDelete() {
        this.deleteYn = 1;
    }

    // Method to update user nickname
    public void update(String nickname) {
        this.nickname = nickname;
    }
}
