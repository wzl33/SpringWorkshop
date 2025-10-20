package sg.nus.iss.javaspring.spring11transaction.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import sg.nus.iss.javaspring.spring11transaction.model.Course;
import sg.nus.iss.javaspring.spring11transaction.service.CourseServiceImp;

@Controller
@RequestMapping("course")
public class CourseController {
    @Autowired
    private CourseServiceImp serviceImp;
    @GetMapping("/list")
    public String list(Model model) {
      model.addAttribute("courses", serviceImp.findAllCourses());
      return "course-list";
    }
    @GetMapping("/create")
    public String Enter(Model model) {
        model.addAttribute("course", new Course());
        return "create-course";
    }
    @PostMapping("/create")
    public String create(@ModelAttribute("course")Course course, Model model) {
        serviceImp.createCourse(course);
        System.out.println(course);
        return "redirect:/course/create";
    }

}
