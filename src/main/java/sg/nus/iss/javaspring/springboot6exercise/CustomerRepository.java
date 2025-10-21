package sg.nus.iss.javaspring.springboot6exercise;

import org.springframework.data.jpa.repository.JpaRepository;
import sg.nus.iss.javaspring.springboot6exercise.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer,Integer> {
}
