package com.example.diary;

import com.example.diary.entity.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Optional;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    public UserDetailsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * userId를 기반으로 사용자 정보를 로드하는 메서드.
     * Spring Security의 AuthenticationProvider에 의해 호출됩니다.
     * @param userId 로그인 시 사용자가 입력한 사용자 ID
     * @return UserDetails 인터페이스를 구현한 사용자 객체
     * @throws UsernameNotFoundException 사용자를 찾을 수 없거나 탈퇴한 사용자인 경우
     */
    @Override
    public UserDetails loadUserByUsername(String userId) throws UsernameNotFoundException {
        // userId와 deleteYn = 0인 사용자를 찾아옵니다.
        // 탈퇴한 사용자(deleteYn = 1)는 여기서 걸러집니다.
        Optional<User> userOptional = userRepository.findByUserIdAndDeleteYn(userId, 0);

        User user = userOptional
                .orElseThrow(() -> new UsernameNotFoundException("사용자를 찾을 수 없거나 이미 탈퇴한 사용자입니다: " + userId));

        // User 엔티티를 Spring Security의 UserDetails 객체로 변환하여 반환합니다.
        // 여기서는 간단하게 권한을 비워두었습니다.
        return new org.springframework.security.core.userdetails.User(
                user.getUserId(),
                user.getPassword(),
                Collections.emptyList()
        );
    }
}
