package sg.nus.iss.javaspring.springboot9bexercise.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import sg.nus.iss.javaspring.springboot9bexercise.model.CreditCard;
import sg.nus.iss.javaspring.springboot9bexercise.model.Customer;
import sg.nus.iss.javaspring.springboot9bexercise.repository.CreditCardRepository;
import sg.nus.iss.javaspring.springboot9bexercise.repository.CustomerRepository;
import sg.nus.iss.javaspring.springboot9bexercise.validator.CreditCardValidator;
import sg.nus.iss.javaspring.springboot9bexercise.validator.CustomerValidator;

@Controller
public class CustomerController {
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private CustomerValidator customerValidator;
    @Autowired
    private CreditCardRepository creditCardRepository;
    @Autowired
    private CreditCardValidator creditCardValidator;


    @GetMapping("customer/createCustomer")
    public String EnterPage(Model model) {
        model.addAttribute("customer", new Customer());
        return "createCustomer";
    }

    @InitBinder("customer")
    public void initCustomerBinder(WebDataBinder binder) {
        binder.addValidators(customerValidator);

    }
    @InitBinder("creditCard")
    public void initCreditCardBinder(WebDataBinder binder) {
        binder.addValidators(creditCardValidator);
    }
    @PostMapping("customer/createCustomer")
    public String CreateCustomer(@Valid @ModelAttribute("customer")Customer customer, BindingResult bindingResult, HttpSession session,Model  model){
        if(bindingResult.hasErrors()){
            return "createCustomer";
        }
        customerRepository.save(customer);
        session.setAttribute(customer.getName(), customer);
        model.addAttribute("creditCard", new CreditCard());
        return "createCard";
    }
    @PostMapping("customer/createCard")
    public String CreateCreditCard(@Valid @ModelAttribute("creditCard") CreditCard creditCard, BindingResult bindingResult, HttpSession session){
        if(bindingResult.hasErrors()){
            return "createCard";
        }
        creditCardRepository.save(creditCard);
        session.setAttribute(creditCard.getCardNumber(), creditCard);
        return "success";
    }
}
