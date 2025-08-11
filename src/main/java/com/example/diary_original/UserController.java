package com.example.diary;

import com.example.diary.dto.SignupDto;
import com.example.diary.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.security.Principal;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        // UserRepository는 컨트롤러가 아닌 서비스 계층에서 사용해야 하므로 제거했습니다.
        this.userService = userService;
    }

    // 회원가입 API
    // SignupDto를 사용하여 요청 본문을 받습니다.
    @PostMapping("/signup")
    public ResponseEntity<String> signup(@Valid @RequestBody SignupDto signupDto) {
        try {
            userService.signup(signupDto);
            return ResponseEntity.status(HttpStatus.CREATED).body("회원가입이 완료되었습니다.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("회원가입 실패: " + e.getMessage());
        }
    }

    // 계정 탈퇴 API (소프트 삭제)
    // Principal을 사용하여 로그인된 사용자 ID를 직접 서비스로 전달합니다.
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteUser(Principal principal) {
        try {
            // principal.getName()은 Spring Security에서 인증된 사용자의 ID(username)를 반환합니다.
            userService.softDeleteUser(principal.getName());
            return ResponseEntity.ok("계정이 성공적으로 탈퇴되었습니다.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("계정 탈퇴 실패: " + e.getMessage());
        }
    }
}
