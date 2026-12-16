package com.chogan.usermanagement.dto;

public record UserDto(
        Long id,
        String firstName,
        String lastName,
        String email) {
}
