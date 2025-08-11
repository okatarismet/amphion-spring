package com.example.backend.dto;


import jakarta.validation.constraints.NotBlank;

public class UserRegisterRequest {
    @NotBlank
    private String name;
    @NotBlank
    private String surname;
    @NotBlank
    private String phone;
    @NotBlank
    private String password;

    private String nickname;
    private String image;
}
