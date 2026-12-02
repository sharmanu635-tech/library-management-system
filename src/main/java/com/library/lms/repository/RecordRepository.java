package com.library.lms.repository;

import com.library.lms.entity.RecordEntity;
import com.library.lms.enums.RecordStatusEnums;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecordRepository extends JpaRepository<RecordEntity, Integer> {

    List<RecordEntity> findByUserUserId(Integer userId);

    List<RecordEntity> findByBookBookId(Integer bookId);

    long countByUserUserIdAndStatus(Integer userId, RecordStatusEnums status);

    long countByBookBookIdAndStatus(Integer bookId, RecordStatusEnums status);

    boolean existsByUserUserIdAndBookBookIdAndStatus(Integer userId, Integer bookId, RecordStatusEnums status);
}