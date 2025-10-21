package sg.nus.iss.javaspring.springboot8workshop1.controller;
import jakarta.annotation.PostConstruct;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import sg.nus.iss.javaspring.springboot8workshop1.model.Product;
import sg.nus.iss.javaspring.springboot8workshop1.repository.ProductRepository;


@Controller
public class ProductController {
    @Autowired
    private ProductRepository pservice;
    @PostConstruct
    public void CreateProduct() {
        Product a = new Product("a", 23.5, "aa", "a");
        pservice.save(a);
        Product b = new Product("b", 23.6, "bb", "b");
        pservice.save(b);
    }
    // find a product to display for deletion
    @GetMapping(value = "/product/details/{id}")
    public String displayProduct(@PathVariable("id") Integer id,
                                 Model model) {

        model.addAttribute("product", pservice.findProductById(id));
        return "displayProduct";
    }
    // delete a product
    @PostMapping(value = "/product/delete")
    public String deleteProduct(@ModelAttribute("product") @Valid Product product, BindingResult bindingResult,
                                Model model)
    {
        pservice.delete(product);
        return "redirect:/";
    }
    // find a product for editing
    @GetMapping(value = "/product/edit/{id}")
    public String editProductForm(@PathVariable("id") Integer id,
                                  Model model) {
        model.addAttribute("product", pservice.findProductById(id));
        return "editProduct";
    }
    // save an edited product record
    @PostMapping(value = "/product/save")
    public String saveProduct(@ModelAttribute("product") @Valid
                                  Product product, BindingResult bindingResult,
                              Model model) {
        if (bindingResult.hasErrors()) {
            return "editProduct";
        }
        pservice.save(product);
        return "redirect:/";
    }
}
