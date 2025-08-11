package com.example.diary_original.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UserResponseDto {
    private Long id;
    private String userId;
    private String nickname;
}
