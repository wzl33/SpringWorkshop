package sg.nus.iss.javaspring.springboot9bdemo.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import sg.nus.iss.javaspring.springboot9bdemo.model.User;
import sg.nus.iss.javaspring.springboot9bdemo.repository.UserRepository;
@Controller
public class UserController {
    @Autowired
    private UserRepository userRepository;
    private User user;
   @GetMapping("/login")
    public String Enter(Model model){
       model.addAttribute("User",new User());
       return "login";
    }
    @PostMapping("/login")
    public String Login(@Valid @ModelAttribute("User")User user, BindingResult bindingResult, HttpSession session, Model model){

        if(bindingResult.hasErrors()){
           return "login";
        }
        else {
            userRepository.save(user);
            session.setAttribute(user.getUsername(),user);
            model.addAttribute("success","Login Success");

            return "Success";
        }

    }
}
