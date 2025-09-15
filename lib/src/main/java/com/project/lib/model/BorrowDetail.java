package com.project.lib.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Data;

@Entity
@Table(name = "borrowdetails")
@Builder
@Data
public class BorrowDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // id tự tăng
    private Long id;
    @Column(name = "bookId")
    private Long bookId;
    @Column(name = "quantity")
    private Long quantity;

}
