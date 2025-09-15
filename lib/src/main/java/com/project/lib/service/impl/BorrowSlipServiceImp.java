package com.project.lib.service.impl;

import java.util.List;
import java.util.Optional;

import javax.management.RuntimeErrorException;

import org.springframework.stereotype.Service;

import com.project.lib.dto.BorrowSlipDTO;
import com.project.lib.model.BorrowSlip;
import com.project.lib.model.User;
import com.project.lib.repository.BorrowSlipRepository;
import com.project.lib.repository.UserRepository;
import com.project.lib.service.BorrowSlipService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class BorrowSlipServiceImp implements BorrowSlipService {
    private final UserRepository userRepository;

    private final BorrowSlipRepository borrowSlipRepository;

    @Override
    public BorrowSlip create(BorrowSlipDTO borrowSlipDTO) {
        User existingUser = userRepository.findById(borrowSlipDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("Không tồn tại user với id =" + borrowSlipDTO.getUserId()));

        BorrowSlip borrowSlip = new BorrowSlip();
        borrowSlip.setUser(existingUser);
        borrowSlip.setBorrowDate(borrowSlipDTO.getBorrowDate());
        borrowSlip.setReturnDate(borrowSlipDTO.getReturnDate());
        borrowSlip.setStatus("BORROWED");
        borrowSlipRepository.save(borrowSlip);
        return borrowSlip;

    }

    @Override
    public Optional<BorrowSlip> getBorrowSlipByID(Long id) {
        return borrowSlipRepository.findById(id);
    }

    @Override
    public BorrowSlip updateBorrowSlip(Long id, BorrowSlipDTO borrowSlipDTO) throws Exception {
        BorrowSlip borrowSlip = borrowSlipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ko tìm thấy id"));
        borrowSlip.setBorrowDate(borrowSlipDTO.getBorrowDate());
        borrowSlip.setReturnDate(borrowSlipDTO.getReturnDate());
        borrowSlip.setStatus(borrowSlipDTO.getStatus());
        borrowSlipRepository.save(borrowSlip);
        return borrowSlip;

    }

    @Override
    public void deleteBorrowSlip(Long id) throws Exception {
        borrowSlipRepository.deleteById(id);
    }

    @Override
    public List<BorrowSlip> getBorrowSlipByUserId(Long userId) throws Exception {
        if (userRepository.existsById(userId)) {
            return borrowSlipRepository.findByUserId(userId);
        }
        throw new RuntimeException("User không tồn tại với id:" + userId);

    }

    @Override
    public List<BorrowSlip> getByStatus(String status) {
        throw new RuntimeErrorException(null);
    }

    @Override
    public BorrowSlip updateStatus(Long id, String status) {
        BorrowSlip borrowSlip = borrowSlipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ko tìm thấy phiếu mượn với id = " + id));
        borrowSlip.setStatus(status);
        borrowSlipRepository.save(borrowSlip);
        return borrowSlip;
    }

}
