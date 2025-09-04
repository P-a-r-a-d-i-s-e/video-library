package com.sololevelingdev.service.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CreateUserDto {
    String firstName;
    String lastName;
    String email;
    String createPassword;
    String confirmPassword;
}
