package com.project.lib.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.project.lib.dto.BookDTO;
import com.project.lib.dto.BorrowSlipDTO;
import com.project.lib.dto.UserDTO;
import com.project.lib.model.Book;
import com.project.lib.model.BorrowSlip;
import com.project.lib.service.BorrowSlipService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("api/v1/borrowslips")
@AllArgsConstructor
public class BorrowSlipController {
    private final BorrowSlipService borrowSlipService;

    @PostMapping("/")
    public ResponseEntity<?> createBorrowSlip(@Valid @RequestBody BorrowSlipDTO borrowSlipDTO) {
        BorrowSlip borrowSlip = borrowSlipService.create(borrowSlipDTO);
        return ResponseEntity.ok(borrowSlip);
    }

    @GetMapping("{id}")
    public ResponseEntity<?> getBorrowSlipById(@PathVariable long id) {
        Optional<BorrowSlip> borrowSlip = borrowSlipService.getBorrowSlipByID(id);
        return ResponseEntity.ok(borrowSlip);
    }

    @GetMapping("/")
    public ResponseEntity<?> getBorrowSlipByUserId(@RequestParam("userId") Long userId) throws Exception {
        List<BorrowSlip> borrowSlip = borrowSlipService.getBorrowSlipByUserId(userId);
        return ResponseEntity.ok(borrowSlip);
    }

    @PutMapping("{id}")
    public ResponseEntity<?> updateBorrowSlip(@Valid @RequestBody BorrowSlipDTO borrowSlipDTO, @PathVariable Long id)
            throws Exception {
        BorrowSlip borrowSlip = borrowSlipService.updateBorrowSlip(id, borrowSlipDTO);
        return ResponseEntity.ok(borrowSlip);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> deleteBorrrowSlip(@PathVariable Long id) throws Exception {
        borrowSlipService.deleteBorrowSlip(id);
        return ResponseEntity.ok("Xóa thành công");
    }

    @PatchMapping("{id}")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestParam("status") String status)
            throws Exception {
        BorrowSlip borrowSlip = borrowSlipService.updateStatus(id, status);
        return ResponseEntity.ok(borrowSlip);
    }
}
