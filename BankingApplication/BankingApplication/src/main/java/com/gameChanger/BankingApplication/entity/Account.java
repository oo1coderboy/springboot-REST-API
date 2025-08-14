package com.gameChanger.BankingApplication.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "acc_no")
    private String accountNumber;
    @Column(name = "acc_holder")
    private String accountHolder;
    @Column(name = "bal")
    private double balance;
    @Column(name = "acc_type")
    private String accountType;
    @Column(name = "created_at")
    private LocalDate createdAt;
}
