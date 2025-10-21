package sg.nus.iss.javaspring.springboot8workshop2.dafesty.interfacemethods;
import sg.nus.iss.javaspring.springboot8workshop2.dafesty.model.Country;

import java.util.List;
public interface CountryInterface {
    public List<Country> findAllCountries();
}
