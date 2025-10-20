package sg.nus.iss.javaspring.springboot9aexercise.repository;
import org.springframework.stereotype.Repository;
import sg.nus.iss.javaspring.springboot9aexercise.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
@Repository
public interface UserRepository extends JpaRepository<User,Integer>{
}
