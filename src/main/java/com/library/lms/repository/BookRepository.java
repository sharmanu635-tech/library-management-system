package com.library.lms.repository;

import com.library.lms.entity.BookEntity;
import com.library.lms.enums.CategoryEnums;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<BookEntity, Integer> {

    Optional<BookEntity> findByIsbn(String isbn);

    boolean existsByIsbn(String isbn);

    List<BookEntity> findByTitleContainingIgnoreCase(String title);

    List<BookEntity> findByCategory(CategoryEnums category);

    Page<BookEntity> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    Page<BookEntity> findByCategory(CategoryEnums category, Pageable pageable);
}