package sg.nus.iss.javaspring.springboot9bexercise.validator;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import sg.nus.iss.javaspring.springboot9bexercise.model.CreditCard;
@Component
public class CreditCardValidator implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return CreditCard.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        CreditCard creditCard=(CreditCard)  target;
        if (!creditCard.getCardNumber().isEmpty() && creditCard.getCVV().isEmpty()) {
            errors.rejectValue("CVV", "creditCard.CVV.empty", "CVV is required");
        }
        else if (!creditCard.getCardNumber().isEmpty() && creditCard.getExpiration().isEmpty()) {
            errors.rejectValue("expiration", "creditCard.expiration.empty", "Expiration is required");
        }
    }
}
