package com.example.diary_original;

import com.example.diary.dto.DiaryResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/diaries")
public class DiaryApiController {

    @Autowired
    private DiaryService diaryService;

    /**
     * 전체 일기 목록을 조회합니다.
     * @return 일기 목록 DTO와 HTTP 상태 코드
     */
    @GetMapping
    public ResponseEntity<List<DiaryResponseDto>> getAllDiaries() {
        List<DiaryResponseDto> diaries = diaryService.getAllDiaries();
        return new ResponseEntity<>(diaries, HttpStatus.OK);
    }

    /**
     * 특정 사용자의 일기 목록을 조회합니다.
     * @param userId 사용자 ID
     * @return 일기 목록 DTO와 HTTP 상태 코드
     */
    @GetMapping("/users/{userId}")
    public ResponseEntity<List<DiaryResponseDto>> getDiariesByUserId(@PathVariable Long userId) {
        List<DiaryResponseDto> diaries = diaryService.getDiariesByUserId(userId);
        return new ResponseEntity<>(diaries, HttpStatus.OK);
    }
}
