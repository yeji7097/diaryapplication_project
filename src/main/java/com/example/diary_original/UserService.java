package com.example.diary;

import com.example.diary.dto.SignupDto;
import com.example.diary.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final com.example.diary.UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserService(com.example.diary.UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * 회원가입 메서드.
     * 아이디와 닉네임의 중복을 검사하고, 비밀번호를 암호화하여 저장합니다.
     * @param signupDto 회원가입 정보를 담고 있는 DTO
     */
    public void signup(SignupDto signupDto) {
        // 활성화된(deleteYn = 0) 아이디 중복 검사
        if (userRepository.existsByUserIdAndDeleteYn(signupDto.getUserId(), 0)) {
            throw new IllegalArgumentException("이미 사용 중인 아이디입니다.");
        }
        // 활성화된(deleteYn = 0) 닉네임 중복 검사
        if (userRepository.findByNicknameAndDeleteYn(signupDto.getNickname(), 0).isPresent()) {
            throw new IllegalArgumentException("이미 사용 중인 닉네임입니다.");
        }

        // 비밀번호 암호화
        String encodedPassword = passwordEncoder.encode(signupDto.getPassword());

        // 새로운 User 객체 생성: User 엔티티의 생성자에 맞춰 deleteYn 값을 함께 전달
        User user = new User(
                signupDto.getUserId(),
                encodedPassword,
                signupDto.getNickname(),
                0 // 새로운 사용자의 deleteYn 기본값 0 (사용)
        );

        userRepository.save(user);
    }

    /**
     * 사용자 계정을 비활성화(soft delete)하는 메서드.
     * @param userId 비활성화할 사용자의 ID
     */
    @Transactional
    public void softDeleteUser(String userId) {
        // 활성화된(deleteYn = 0) 사용자만 찾기
        User user = userRepository.findByUserIdAndDeleteYn(userId, 0)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));

        // User 엔티티의 softDelete 메서드 호출
        user.softDelete();
    }
}
