package sg.nus.iss.javaspring.spring11transaction.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import sg.nus.iss.javaspring.spring11transaction.model.Course;
import sg.nus.iss.javaspring.spring11transaction.service.CourseServiceImp;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api")
public class CourseController {
    @Autowired
    private CourseServiceImp serviceImp;
    @GetMapping("/courses")
    public List<Course> findAllCourses() {
      return serviceImp.findAllCourses();
    }
    @GetMapping("/courses/{id}")
    public ResponseEntity<Course> findById(@PathVariable("id")int id) {
    Optional<Course> findCourse=serviceImp.findById(id);
    if (findCourse.isPresent()) {
    Course findcourse=findCourse.get();
    return new ResponseEntity<Course>(findcourse, HttpStatus.OK);
    }
    return new ResponseEntity<Course>(HttpStatus.NOT_FOUND);
    }
    @PostMapping("/courses")
    public ResponseEntity<Course> create(@RequestBody Course course) {
        serviceImp.createCourse(course);
        System.out.println(course);
        return new ResponseEntity<>(course, HttpStatus.CREATED);
    }
    @DeleteMapping("/courses/{id}")
    public ResponseEntity<Course> delete(@PathVariable("id")int id) {
        serviceImp.deleteCourse(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @PutMapping("/courses/{id}")
    public ResponseEntity<Course> update(@PathVariable("id")int id, @RequestBody Course course) {
        if (serviceImp.findById(id).isPresent()) {
            Course UpdateCourse = serviceImp.findById(id).get();
            UpdateCourse.setName(course.getName());
            UpdateCourse.setCode(course.getCode());
            UpdateCourse.setDescription(course.getDescription());
            return new ResponseEntity<Course>(UpdateCourse, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
