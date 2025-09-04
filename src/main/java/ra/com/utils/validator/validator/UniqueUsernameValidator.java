package ra.com.utils.validator.validator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ra.com.model.service.ICustomerService;
import ra.com.utils.validator.annotation.UniqueUsername;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

@Component
public class UniqueUsernameValidator implements ConstraintValidator<UniqueUsername, String> {
    private final ICustomerService customerService;

    public UniqueUsernameValidator(ICustomerService customerService) {
        this.customerService = customerService;
    }

    @Override
    public boolean isValid(String username, ConstraintValidatorContext constraintValidatorContext) {
        return username != null && !customerService.checkUsernameExist(username);
    }
}
