package com.project.lib.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.lib.model.BorrowSlip;

@Repository
public interface BorrowSlipRepository extends JpaRepository<BorrowSlip, Long> {
    List<BorrowSlip> findByUserId(Long userId);

    List<BorrowSlip> findByStatus(String status);
}
