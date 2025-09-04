package com.sololevelingdev.service.validator;

import lombok.NoArgsConstructor;

import static lombok.AccessLevel.PRIVATE;

@NoArgsConstructor(access = PRIVATE)
public class EmailCheckFormat {

    private static final String REGEX = "^\\w+@[a-zA-Z]+\\.(com|org|ru)$";

    public static boolean isValid(String email) {
        return email.length() < 129 && email.matches(REGEX);
    }
}
