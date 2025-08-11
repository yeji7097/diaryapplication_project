package com.example.diary;

import com.example.diary.dto.DiaryResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DiaryService {

    @Autowired
    private com.example.diary.DiaryRepository diaryRepository;

    /**
     * 전체 일기 목록을 최신순으로 가져옵니다.
     * @return 전체 일기 목록 DTO
     */
    @Transactional(readOnly = true)
    public List<DiaryResponseDto> getAllDiaries() {
        // createdDate를 기준으로 내림차순 정렬
        Sort sort = Sort.by(Sort.Direction.DESC, "createdDate");
        return diaryRepository.findAll(sort).stream()
                .map(DiaryResponseDto::new)
                .collect(Collectors.toList());
    }

    /**
     * 특정 사용자가 작성한 일기 목록을 최신순으로 가져옵니다.
     * @param userId 사용자 ID
     * @return 사용자가 작성한 일기 목록 DTO
     */
    @Transactional(readOnly = true)
    public List<DiaryResponseDto> getDiariesByUserId(Long userId) {
        // createdDate를 기준으로 내림차순 정렬
        Sort sort = Sort.by(Sort.Direction.DESC, "createdDate");

        // userId를 기준으로 일기 목록을 조회하고, DTO로 변환
        return diaryRepository.findByUser_Id(userId, sort).stream()
                .map(DiaryResponseDto::new)
                .collect(Collectors.toList());
    }
}
