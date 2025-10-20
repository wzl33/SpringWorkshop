package sg.nus.iss.javaspring.spring9cexercise.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/product")
public class ProductController {
    @GetMapping("/list")
    public String list(HttpSession session){
        String username = (String) session.getAttribute("username");
   // if (username != null&& !username.isEmpty()){
        return "product-list";
        //}
    //return "login";
    }
    @GetMapping("/create")
    public String create(HttpSession session){
        String username = (String) session.getAttribute("username");
      //  if (username != null&& !username.isEmpty()){
            return "product-create";
       // }
        //return "login";
    }
}
