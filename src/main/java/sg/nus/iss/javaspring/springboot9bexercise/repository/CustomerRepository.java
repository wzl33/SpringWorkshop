package sg.nus.iss.javaspring.springboot9bexercise.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import sg.nus.iss.javaspring.springboot9bexercise.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}
