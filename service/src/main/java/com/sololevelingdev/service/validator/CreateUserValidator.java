package com.sololevelingdev.service.validator;

import com.sololevelingdev.service.dto.CreateUserDto;
import lombok.NoArgsConstructor;

import static lombok.AccessLevel.PRIVATE;

@NoArgsConstructor(access = PRIVATE)
public class CreateUserValidator implements Validator<CreateUserDto> {

    private static final CreateUserValidator INSTANCE = new CreateUserValidator();

    @Override
    public ValidationResult isValid(CreateUserDto object) {
        var validationResult = new ValidationResult();
        if (!NameCheckFormat.isValid(object.getFirstName(), object.getLastName())){
            validationResult.add(Error.of("invalid.name", "FirstName or LastName is invalid."));
        }
        if (!EmailCheckFormat.isValid(object.getEmail())) {
            validationResult.add(Error.of("invalid.email", "Email is invalid."));
        } else if (!EmailCheckUnique.isUnique(object.getEmail())) {
            validationResult.add(Error.of("invalid.email", "The email you have provided is already associated with an account."));
        }
        if (!PasswordCheck.isValid(object.getCreatePassword(), object.getConfirmPassword())){
            validationResult.add(Error.of("invalid.password", "Password is invalid."));
        }
        return validationResult;
    }

    public static CreateUserValidator getInstance() {
        return INSTANCE;
    }
}
