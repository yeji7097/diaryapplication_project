package com.example.diary;

import com.example.diary.dto.LoginDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.io.IOException;

public class JsonUsernamePasswordAuthenticationFilter extends UsernamePasswordAuthenticationFilter {

    private final ObjectMapper objectMapper;

    public JsonUsernamePasswordAuthenticationFilter(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    /**
     * Attempts to authenticate the user from the JSON request body.
     * Overrides the default behavior of UsernamePasswordAuthenticationFilter.
     */
    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException {
        // Only process POST requests.
        if (!request.getMethod().equals("POST")) {
            throw new AuthenticationServiceException("Authentication method not supported: " + request.getMethod());
        }

        try {
            // Read the JSON request body from the input stream.
            LoginDto loginDto = objectMapper.readValue(request.getInputStream(), LoginDto.class);

            // Create an authentication token using the userId and password from the DTO.
            // This token will be passed to the AuthenticationManager for authentication.
            UsernamePasswordAuthenticationToken authRequest = new UsernamePasswordAuthenticationToken(
                    loginDto.getUserId(), // Use userId from LoginDto
                    loginDto.getPassword() // Use password from LoginDto
            );

            // Set the details of the authentication request.
            setDetails(request, authRequest);

            // Delegate the authentication process to the AuthenticationManager.
            return this.getAuthenticationManager().authenticate(authRequest);

        } catch (IOException e) {
            // Throw an exception if the request body cannot be parsed.
            throw new AuthenticationServiceException("Failed to parse authentication request body", e);
        }
    }
}
