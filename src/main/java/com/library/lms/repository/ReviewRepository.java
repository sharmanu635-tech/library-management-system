package com.library.lms.repository;

import com.library.lms.entity.ReviewEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<ReviewEntity, Integer> {

    List<ReviewEntity> findByBookBookId(Integer bookId);

    boolean existsByUserUserIdAndBookBookId(Integer userId, Integer bookId);
}