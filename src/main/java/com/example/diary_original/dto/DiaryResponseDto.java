package com.example.diary_original.dto;

import com.example.diary.entity.Diary;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class DiaryResponseDto {
    private Long id;
    private String title;
    private String content;
    private String author;
    private LocalDateTime createdAt;

    // Diary 엔티티를 인자로 받는 생성자 추가
    public DiaryResponseDto(Diary diary) {
        this.id = diary.getId();
        this.title = diary.getTitle();
        this.content = diary.getContent();
        this.createdAt = diary.getCreatedAt();

        // 사용자 정보가 존재하는 경우에만 닉네임 설정
        if (diary.getUser() != null) {
            this.author = diary.getUser().getNickname();
        }
    }
}
