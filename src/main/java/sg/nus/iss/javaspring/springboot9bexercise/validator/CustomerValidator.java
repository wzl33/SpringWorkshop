package sg.nus.iss.javaspring.springboot9bexercise.validator;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import sg.nus.iss.javaspring.springboot9bexercise.model.Customer;
import org.springframework.validation.Validator;

import java.util.Arrays;
import java.util.List;
@Component
public class CustomerValidator implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return Customer.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Customer customer = (Customer) target;
        String gender = customer.getGender();
        if (gender !=null && !gender.trim().isEmpty()) {
            List<String> OKGender = Arrays.asList("Male", "Female");
            String trimGender = gender.trim();
            if (!OKGender.contains(trimGender)) {
                errors.rejectValue("gender", "customer.gender.invalid", "Invalid Gender");
            }
        }
    }
}
