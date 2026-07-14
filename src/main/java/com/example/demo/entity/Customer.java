package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;


@Entity
@Table(name="customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
	
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;


	    private String firstName;


	    private String lastName;


	    @Column(unique = true, nullable = false)
	    private String email;


	    private String phone;


	    private String password;


	    private String role = "CUSTOMER";


	    private LocalDateTime createdDate =
	            LocalDateTime.now();



	    @OneToMany(
	            mappedBy = "customer",
	            cascade = CascadeType.ALL
	    )
	    private List<Account> accounts;



}
