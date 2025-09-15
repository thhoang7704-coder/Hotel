package com.project.lib.service;

import java.util.List;
import java.util.Optional;

import com.project.lib.dto.BorrowSlipDTO;
import com.project.lib.model.BorrowSlip;

public interface BorrowSlipService {
    BorrowSlip create(BorrowSlipDTO borrowSlipDTO);

    Optional<BorrowSlip> getBorrowSlipByID(Long id);

    List<BorrowSlip> getBorrowSlipByUserId(Long userId) throws Exception;

    BorrowSlip updateBorrowSlip(Long id, BorrowSlipDTO borrowSlipDTO) throws Exception;

    void deleteBorrowSlip(Long id) throws Exception;

    List<BorrowSlip> getByStatus(String status);

    BorrowSlip updateStatus(Long id, String status);
}
