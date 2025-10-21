package sg.nus.iss.javaspring.springboot8workshop2.dafesty.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import sg.nus.iss.javaspring.springboot8workshop2.dafesty.model.Country;

public interface CountryRepository extends JpaRepository<Country, Integer> {
}
