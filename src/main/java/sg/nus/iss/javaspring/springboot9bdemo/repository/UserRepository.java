package sg.nus.iss.javaspring.springboot9bdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sg.nus.iss.javaspring.springboot9bdemo.model.User;

public interface UserRepository extends JpaRepository<User,Integer> {
}
