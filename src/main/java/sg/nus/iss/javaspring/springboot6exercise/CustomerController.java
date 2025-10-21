package sg.nus.iss.javaspring.springboot6exercise;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import sg.nus.iss.javaspring.springboot6exercise.model.Customer;
import org.springframework.ui.Model;
@Controller
public class CustomerController {
    @Autowired
    CustomerRepository customerRepository;
    @GetMapping("/display-customer")
    public String DisplayCustomer(Model model) {
        Customer david = new Customer();
        david.setId(6);
        david.setName("David");
        david.setHandPhoneNumber("22");
        david.setAddress("Night city");

        model.addAttribute("david",david);
        return "display-customer";
    }

        @PostMapping("/save-customer")
        public String SaveCustomer(@ModelAttribute Model model, Customer customer) {
        customerRepository.save(customer);
        System.out.println(customer.toString());
        return  "message";
        }
    }



