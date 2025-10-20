package sg.nus.iss.javaspring.spring11transaction.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sg.nus.iss.javaspring.spring11transaction.model.Course;
import sg.nus.iss.javaspring.spring11transaction.repository.CourseRepository;

import java.util.List;

@Transactional(readOnly=true)
@Service
public class CourseServiceImp implements CourseInterface {
@Autowired
private CourseRepository crud;


    @Override
    public List<Course> findAllCourses() {
        return  crud.findAll();
    }
    @Override
    @Transactional(readOnly=false)
    public Course createCourse(Course course) {
        return crud.save(course);
    }
}
