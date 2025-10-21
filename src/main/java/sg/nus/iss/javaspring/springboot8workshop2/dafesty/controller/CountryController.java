package sg.nus.iss.javaspring.springboot8workshop2.dafesty.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import sg.nus.iss.javaspring.springboot8workshop2.dafesty.interfacemethods.CountryInterface;
import sg.nus.iss.javaspring.springboot8workshop2.dafesty.model.Country;
import sg.nus.iss.javaspring.springboot8workshop2.dafesty.service.CountryImplementation;

import java.util.List;

@Controller
public class CountryController {
    @Autowired
    private CountryInterface cservice;
    @Autowired
    public void setCountryService(CountryImplementation cserviceImpl){
        this.cservice = cserviceImpl;
    }
    @RequestMapping("/countries")
    public String getSearchCountry(Model model){
        model.addAttribute("countries",cservice.findAllCountries());
        return "displayCountries";
    }
}
