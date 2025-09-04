package ra.com.utils.validator.validator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ra.com.model.service.ICustomerService;
import ra.com.utils.validator.annotation.UniqueEmail;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

@Component
public class UniqueEmailValidator implements ConstraintValidator<UniqueEmail, String> {
    private final ICustomerService customerService;

    public UniqueEmailValidator(ICustomerService customerService) {
        this.customerService = customerService;
    }

    @Override
    public boolean isValid(String email, ConstraintValidatorContext constraintValidatorContext) {
        return email != null && !customerService.checkEmailExist(email);
    }
}
