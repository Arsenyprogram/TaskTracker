package ru.abramov.TackTracker.util;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import ru.abramov.TackTracker.dto.PersonDto;

public class PasswordMatchesValidator implements ConstraintValidator<PasswordMatches, PersonDto> {

    @Override
    public void initialize(PasswordMatches constraintAnnotation) {

    }

    @Override
    public boolean isValid(PersonDto personDto, ConstraintValidatorContext context) {
        if (personDto == null) {
            return true;
        }

        String password = personDto.getPassword();
        String confirm = personDto.getPasswordConfirm();

        if (password == null || confirm == null) {
            return false;
        }

        boolean matches = password.equals(confirm);

        if (!matches) {

            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
                    .addPropertyNode("passwordConfirm")
                    .addConstraintViolation();
        }

        return matches;
    }
}

