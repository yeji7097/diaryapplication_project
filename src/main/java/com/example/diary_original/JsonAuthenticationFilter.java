package com.example.diary;

import com.example.diary.dto.LoginDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.io.IOException;

public class JsonAuthenticationFilter extends UsernamePasswordAuthenticationFilter {

    private final ObjectMapper objectMapper;

    public JsonAuthenticationFilter(AuthenticationManager authenticationManager, ObjectMapper objectMapper) {
        super(authenticationManager);
        this.objectMapper = objectMapper;
    }

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException {
        // 요청 본문의 Content-Type이 application/json인지 확인
        if (!request.getContentType().equals("application/json")) {
            return super.attemptAuthentication(request, response);
        }

        try {
            // 요청 본문의 JSON을 LoginDto 객체로 파싱합니다.
            LoginDto loginDto = objectMapper.readValue(request.getInputStream(), LoginDto.class);

            // 파싱된 userId와 password를 사용하여 인증 토큰을 생성합니다.
            UsernamePasswordAuthenticationToken authRequest = new UsernamePasswordAuthenticationToken(
                    loginDto.getUserId(),
                    loginDto.getPassword()
            );

            // 생성된 토큰을 AuthenticationManager에 전달하여 인증을 시도합니다.
            setDetails(request, authRequest);
            return this.getAuthenticationManager().authenticate(authRequest);
        } catch (IOException e) {
            throw new RuntimeException("JSON 파싱 오류", e);
        }
    }
}
