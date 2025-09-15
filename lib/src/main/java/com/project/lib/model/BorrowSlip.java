package com.project.lib.model;

import java.sql.Date;

import org.hibernate.annotations.JdbcTypeCode;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "borrowslips")
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BorrowSlip {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // id tự tăng
    private Long id;
    // User 1 - n BS
    @ManyToOne
    @JoinColumn(name = "userId")
    private User user;
    @Column(name = "borrowDate")
    private Date borrowDate;
    @Column(name = "returnDate")
    private Date returnDate;
    @Column(name = "status")
    private String status;

}
