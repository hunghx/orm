package ra.com.utils.validator.validator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ra.com.model.service.ICustomerService;
import ra.com.utils.validator.annotation.UniquePhone;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
@Component
public class UniquePhoneValidator implements ConstraintValidator<UniquePhone, String> {
    private final ICustomerService customerService;

    public UniquePhoneValidator(ICustomerService customerService) {
        this.customerService = customerService;
    }
    @Override
    public boolean isValid(String phone, ConstraintValidatorContext constraintValidatorContext) {
        return phone != null && !customerService.checkPhoneExist(phone);
    }
}
