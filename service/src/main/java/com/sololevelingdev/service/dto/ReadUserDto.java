package com.sololevelingdev.service.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class ReadUserDto {
    String id;
    String firstName;
    String lastName;
    String email;
    String role;
}
