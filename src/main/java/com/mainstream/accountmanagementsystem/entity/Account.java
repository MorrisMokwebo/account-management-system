package com.mainstream.accountmanagementsystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name ="account_details" )
public class Account {

    @Id
    @Column(name = "account_id")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column(name = "account_type")
    @NotEmpty(message = "account type may not be empty")
    private String  accountType;

    @Column(name = "account_number")
    @NotEmpty(message = "account number may not be empty")
    private String accountNumber;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "account_balance")
    private BigDecimal balance = new BigDecimal(0);


}
