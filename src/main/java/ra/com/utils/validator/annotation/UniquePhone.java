package ra.com.utils.validator.annotation;

import ra.com.utils.validator.validator.UniquePhoneValidator;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = UniquePhoneValidator.class)
@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface UniquePhone {
    String message() default "Số điện thoại đã tồn tại.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
