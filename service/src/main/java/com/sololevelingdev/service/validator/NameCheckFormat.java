package com.sololevelingdev.service.validator;

import lombok.NoArgsConstructor;

import static lombok.AccessLevel.PRIVATE;

@NoArgsConstructor(access = PRIVATE)
public class NameCheckFormat {

    private static final String REGEX = "^[a-zA-Z]+$";

    public static boolean isValid(String firstName, String lastName) {
        return firstName.length() < 129 && lastName.length() < 129 && firstName.matches(REGEX) && lastName.matches(REGEX);
    }
}
