package com.example.backend.dto;

import com.example.backend.model.DjProfile;
import com.example.backend.model.Role;
import org.hibernate.validator.constraints.UUID;

import java.util.Date;

public class UserResponse {
    private UUID id;

    private String name;

    private String surname;

    private Role role;

    private Date createdAt;

    private DjProfile djProfile;

    private String image;
}
