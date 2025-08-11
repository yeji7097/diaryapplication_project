package com.example.diary_original.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LoginDto {

    // 아이디는 비어 있을 수 없고, 4자 이상 16자 이하여야 합니다.
    @NotBlank(message = "아이디를 입력해주세요.")
    @Size(min = 4, max = 16, message = "아이디는 4자 이상 16자 이하여야 합니다.")
    private String userId;

    // 비밀번호는 비어 있을 수 없고, 8자 이상 15자 이하여야 합니다.
    @NotBlank(message = "비밀번호를 입력해주세요.")
    @Size(min = 8, max = 15, message = "비밀번호는 8자 이상 15자 이하여야 합니다.")
    private String password;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
