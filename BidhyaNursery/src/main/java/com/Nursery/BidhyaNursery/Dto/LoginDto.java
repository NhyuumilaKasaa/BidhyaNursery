package com.Nursery.BidhyaNursery.Dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)

public class LoginDto {
    private Long lid;
    private String signup_email;
    private String signup_password;
}
