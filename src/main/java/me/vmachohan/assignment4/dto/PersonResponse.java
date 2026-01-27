package me.vmachohan.assignment4.dto;

import java.util.List;

public record PersonResponse(
        Long id,
        String type,
        String name,
        String email,
        List<String> subjects
) { }
