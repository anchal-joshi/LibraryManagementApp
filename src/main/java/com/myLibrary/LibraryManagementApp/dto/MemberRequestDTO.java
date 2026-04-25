package com.myLibrary.LibraryManagementApp.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public class MemberRequestDTO {
    public MemberRequestDTO(String name, String email, Long phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public MemberRequestDTO() {
    }

    @NotBlank(message = "Name is required")
    @Size(min = 2, max=30)
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Give a valid email address")
    private String email;

    @NotNull(message = "Phone is required")
    private Long phone;



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getPhone() {
        return phone;
    }

    public void setPhone(Long phone) {
        this.phone = phone;
    }


}
