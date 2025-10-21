package sg.nus.iss.javaspring.spring11transaction.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sg.nus.iss.javaspring.spring11transaction.model.Course;
import sg.nus.iss.javaspring.spring11transaction.repository.CourseRepository;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly=true)
@Component
public class CourseServiceImp implements CourseInterface {
    @Autowired
    private CourseRepository crud;

    @Override
    public List<Course> findAllCourses()
    {
        return  crud.findAll();
    }

    @Override
    public Optional<Course> findById(int id) {
        return crud.findById(id);
    }
    @Override
    @Transactional(readOnly=false)
    public Course createCourse(Course course) {
        crud.save(course);
        return course;
    }

    @Override
    @Transactional(readOnly=false)
    public void deleteCourse(int id) {
    crud.deleteById(id);
    }
}
