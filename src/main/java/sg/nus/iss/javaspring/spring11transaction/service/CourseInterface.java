package sg.nus.iss.javaspring.spring11transaction.service;

import sg.nus.iss.javaspring.spring11transaction.model.Course;

import java.util.List;

public interface CourseInterface {

    List<Course> findAllCourses();
    Course createCourse(Course course);

}
