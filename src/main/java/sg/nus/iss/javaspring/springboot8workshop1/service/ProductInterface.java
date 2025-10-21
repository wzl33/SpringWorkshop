package sg.nus.iss.javaspring.springboot8workshop1.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sg.nus.iss.javaspring.springboot8workshop1.model.Product;

@Service
@Transactional
public interface ProductInterface {
        public Product findProductById(Integer id);
        public void deleteProduct(Product product);


}
