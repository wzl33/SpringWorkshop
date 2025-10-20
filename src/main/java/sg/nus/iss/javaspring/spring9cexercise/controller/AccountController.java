package sg.nus.iss.javaspring.spring9cexercise.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/account")
public class AccountController {
    @GetMapping("/edit")
    public String edit(HttpSession session) {
       // if (session.getAttribute("username") != null) {
        return "account-edit";
        //}
        //return "login";
    }
    @GetMapping("/delete")
    public String delete(HttpSession session) {
       // if (session.getAttribute("username") != null) {
            return "account-delete";
        //}
        //return "login";
    }
}
