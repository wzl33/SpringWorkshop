package sg.nus.iss.javaspring.springboot9aworkshop.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import sg.nus.iss.javaspring.springboot9aworkshop.model.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long> {

}
