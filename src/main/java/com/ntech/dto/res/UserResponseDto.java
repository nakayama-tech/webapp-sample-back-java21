package com.ntech.dto.res;

import lombok.Data;

@Data
public class UserResponseDto {
    private Long id;
    private String name;
    private String email;
    private String password;
    private String message;
}
