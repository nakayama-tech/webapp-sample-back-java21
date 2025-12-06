package com.ntech.model;

import lombok.Data;

@Data
public class UserModel {
    private Long id;
    private String name;
    private String email;
    private String password;
}
