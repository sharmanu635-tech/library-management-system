package com.library.lms.repository;

import com.library.lms.entity.ReservationEntity;
import com.library.lms.enums.ReservationStatusEnums;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReservationRepository extends JpaRepository<ReservationEntity, Integer> {

    List<ReservationEntity> findByUserUserId(Integer userId);

    List<ReservationEntity> findByBookBookId(Integer bookId);

    boolean existsByUserUserIdAndBookBookIdAndStatus(Integer userId, Integer bookId, ReservationStatusEnums status);

    Optional<ReservationEntity> findFirstByBookBookIdAndStatusOrderByReservationDateAsc(
            Integer bookId, ReservationStatusEnums status);
}