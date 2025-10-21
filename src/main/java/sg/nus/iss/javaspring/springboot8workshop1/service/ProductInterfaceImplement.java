package sg.nus.iss.javaspring.springboot8workshop1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sg.nus.iss.javaspring.springboot8workshop1.model.Product;
import sg.nus.iss.javaspring.springboot8workshop1.repository.ProductRepository;
@Service
@Transactional
public class ProductInterfaceImplement implements ProductInterface {
   @Autowired
   private ProductRepository prepo;
    @Override
    public Product findProductById(Integer id) {
        return prepo.findById(id).get()   ;
    }

    @Override
    public void deleteProduct(Product product) {

        prepo.delete(product);
    }
}
