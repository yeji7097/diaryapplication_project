package com.example.diary_original.dto;

import jakarta.validation.constraints.NotBlank;

public class DiaryDto {

    // 클라이언트가 userId를 보내는 것은 보안상 위험하므로 필드를 제거합니다.
    @NotBlank(message = "제목은 비어 있을 수 없습니다.")
    private String title;

    @NotBlank(message = "내용은 비어 있을 수 없습니다.")
    private String content;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
