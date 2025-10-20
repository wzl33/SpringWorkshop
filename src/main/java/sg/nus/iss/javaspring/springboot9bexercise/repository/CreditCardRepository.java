package sg.nus.iss.javaspring.springboot9bexercise.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sg.nus.iss.javaspring.springboot9bexercise.model.CreditCard;
@Repository
public interface CreditCardRepository extends JpaRepository<CreditCard, Integer> {
}
