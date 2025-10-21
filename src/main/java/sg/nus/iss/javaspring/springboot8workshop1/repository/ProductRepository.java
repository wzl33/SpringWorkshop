package sg.nus.iss.javaspring.springboot8workshop1.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sg.nus.iss.javaspring.springboot8workshop1.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer>{

public Product findProductById(Integer id);


}
