package com.example.FocusProBackEnd_VF.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class GoogleAuthRequest {

    @NotBlank
    private String googleToken;

    @NotBlank
    private String email;

    @NotBlank
    private String username;
}