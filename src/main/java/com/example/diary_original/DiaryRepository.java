package com.example.diary;

import com.example.diary.entity.Diary;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DiaryRepository extends JpaRepository<Diary, Long> {
    /**
     * 특정 사용자가 작성한 일기 목록을 정렬하여 조회합니다.
     *
     * @param userId 일기를 조회할 사용자의 ID
     * @param sort 정렬 조건
     * @return 정렬된 일기 목록
     */
    List<Diary> findByUser_Id(Long userId, Sort sort);
}
