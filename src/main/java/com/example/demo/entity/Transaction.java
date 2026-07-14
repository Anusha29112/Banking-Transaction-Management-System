package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Entity
@Table(name="transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Transaction {
	
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;



	    private String transactionType;


	    private BigDecimal amount;



	    private String description;



	    private LocalDateTime transactionDate =
	            LocalDateTime.now();



	    @ManyToOne
	    @JoinColumn(name="account_id")
	    private Account account;

}
