package me.vmachohan.assignment4.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record PersonRequest(
        @NotBlank
        @NotNull
        String type,
        @NotBlank
        String name,
        @Email
        String email,
        List<String> subjects
) {
}
