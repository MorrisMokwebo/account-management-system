package com.mainstream.accountmanagementsystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "account_user")
public class User {

    @Id
    @Column(name = "user_id")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column(name = "first_name",nullable = false)
    @NotEmpty(message = "first name may not be empty")
    private String firstName;

    @Column(name = "last_name",nullable = false)
    @NotEmpty(message = "last name may not be empty")
    private String lastName;

    @Column(name = "identity_number",nullable = false)
    @NotEmpty(message = "identity number may not be empty")
    private String identityNumber;

    @Column(name = "cell_number",length = 10,nullable = false)
    @NotEmpty(message = "cell number may not be empty")
    private String cellNumber;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Account> accounts = new ArrayList<>();


    public void addAccount(Account account){
        accounts.add(account);
        account.setUser(this);
    }


}
