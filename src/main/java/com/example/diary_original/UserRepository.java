package com.example.diary;

import com.example.diary.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // userId로 사용자를 찾아 반환합니다. 삭제 여부(deleteYn)를 함께 사용하여
    // 활성화된 사용자만 조회합니다. (로그인 및 소프트 삭제에 사용)
    Optional<User> findByUserIdAndDeleteYn(String userId, int deleteYn);

    // nickname으로 사용자를 찾아 반환합니다. 삭제 여부(deleteYn)를 함께 사용하여
    // 활성화된 사용자만 조회합니다. (닉네임 중복 검사에 사용)
    Optional<User> findByNicknameAndDeleteYn(String nickname, int deleteYn);

    // userId로 사용자의 존재 여부만 확인합니다. 삭제 여부(deleteYn)를 함께 사용하여
    // 활성화된 사용자의 존재 여부를 확인합니다. (아이디 중복 검사에 사용)
    boolean existsByUserIdAndDeleteYn(String userId, int deleteYn);
}
