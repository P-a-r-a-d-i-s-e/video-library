package com.sololevelingdev.service.validator;

public interface Validator<T> {

    ValidationResult isValid(T object);
}
