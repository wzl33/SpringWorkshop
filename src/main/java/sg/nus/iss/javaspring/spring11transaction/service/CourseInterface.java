package sg.nus.iss.javaspring.spring11transaction.service;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import sg.nus.iss.javaspring.spring11transaction.model.Course;

import java.util.List;
import java.util.Optional;

public interface CourseInterface {

    List<Course> findAllCourses();
    Optional<Course> findById(int id);
    Course createCourse(Course course);
    void deleteCourse(int id);

}
