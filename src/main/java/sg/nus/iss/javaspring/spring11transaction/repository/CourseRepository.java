package sg.nus.iss.javaspring.spring11transaction.repository;
import org.springframework.stereotype.Repository;
import sg.nus.iss.javaspring.spring11transaction.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
@Repository
public interface CourseRepository extends JpaRepository<Course,Integer> {


}
