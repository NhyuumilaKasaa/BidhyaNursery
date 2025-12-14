package com.Nursery.BidhyaNursery.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import lombok.Data;

@Entity
@Table(name="LogIn")
@Data

public class LoginModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="lid", nullable = false, unique = true)
    private Long lid;

    @Column(name="signup_email")
    private String signup_email;

    @Column(name="signup_password")
    private String signup_password;
}
