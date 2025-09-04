package com.sololevelingdev.service.validator;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class ValidationResult {

    @Getter
    private final List<Error> errors = new ArrayList<>();

    public void add(Error err) {
        this.errors.add(err);
    }

    public boolean isValid() {
        return errors.isEmpty();
    }
}
