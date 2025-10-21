package sg.nus.iss.javaspring.springboot8workshop2.dafesty.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sg.nus.iss.javaspring.springboot8workshop2.dafesty.interfacemethods.CountryInterface;
import sg.nus.iss.javaspring.springboot8workshop2.dafesty.model.Country;
import sg.nus.iss.javaspring.springboot8workshop2.dafesty.repository.CountryRepository;

import java.util.List;

@Service
@Transactional
public class CountryImplementation implements CountryInterface {
    @Autowired
    private CountryRepository Repos;
    @Override
    @Transactional
    public List<Country> findAllCountries(){
        return Repos.findAll();
    }
}
