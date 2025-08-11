package com.example.diary.entity;

import com.example.diary.dto.DiaryResponseDto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "diary")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Diary {

    // 아래 세 줄이 새로 추가된 부분입니다.
    // @Id: 이 필드가 이 테이블의 '기본 키(Primary Key)'라고 선언합니다.
    @Id
    // @GeneratedValue: 기본 키의 값을 자동으로 생성해달라고 요청합니다.
    // GenerationType.IDENTITY: MySQL 같은 DB가 자동으로 1씩 증가하는 값을 부여하도록 합니다.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
