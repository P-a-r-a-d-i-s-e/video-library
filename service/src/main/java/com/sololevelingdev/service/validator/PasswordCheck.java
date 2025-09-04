package com.sololevelingdev.service.validator;

import lombok.NoArgsConstructor;

import static lombok.AccessLevel.PRIVATE;

@NoArgsConstructor(access = PRIVATE)
public class PasswordCheck {

    public static boolean isValid(String createPassword, String confirmPassword) {
        return createPassword.equals(confirmPassword) && createPassword.length() < 33;
    }
}
