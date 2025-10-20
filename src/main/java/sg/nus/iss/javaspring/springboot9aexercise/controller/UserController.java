package sg.nus.iss.javaspring.springboot9aexercise.controller;


import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import sg.nus.iss.javaspring.springboot9aexercise.model.User;
import sg.nus.iss.javaspring.springboot9aexercise.service.UsIntImplementation;


@Controller
public class UserController {
    @Autowired
    private UsIntImplementation usIntImplementation;
    private User user;
    @GetMapping("/login")
    public String showLoginPage(){
        return "login";
    }

    @PostMapping  ("/login")
    public String login(@RequestParam String username, @RequestParam String password, Model model, HttpSession sessionObj) {
        System.out.println(username+" "+password);
        User me =usIntImplementation.getUser();
        System.out.println(me);
    if(me.getUsername().equals(username) && me.getPassword().equals(password)){
        sessionObj.setAttribute("user",me);
        return "LoginSuccess";
    }
    else {
        model.addAttribute("error","Wrong Username or Password");
        return "login";
    }
     }

}
