package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;


@Entity
@Table(name="accounts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Account {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(
            unique = true,
            nullable = false
    )
    private String accountNumber;



    private String accountType;



    private BigDecimal balance =
            BigDecimal.ZERO;



    private String status =
            "ACTIVE";



    private LocalDateTime createdDate =
            LocalDateTime.now();



    @ManyToOne
    @JoinColumn(name="customer_id")
    private Customer customer;



    @OneToMany(
            mappedBy = "account",
            cascade = CascadeType.ALL
    )
    private List<Transaction> transactions;



}
