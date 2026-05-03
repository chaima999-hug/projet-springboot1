package edu.isgb.school.controller;

import edu.isgb.school.entities.Course;
import edu.isgb.school.entities.Instructor;
import edu.isgb.school.entities.School;
import edu.isgb.school.entities.Student;
import edu.isgb.school.service.SchoolService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TestSchoolController {

    @Autowired
    private SchoolService schoolService;



    @PostMapping("/schools")
    public School createSchool(@RequestBody School school) {
        return schoolService.createSchool(school);
    }



    @GetMapping("/schools/{id}")
    public School getSchool(@PathVariable Long id) {
        return schoolService.getSchool(id);
    }



    @PostMapping("/students")
    public Student createStudent(@RequestBody Student student) {
        return schoolService.createStudent(student);
    }



    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return schoolService.getAllStudents();
    }



    @PostMapping("/instructors")
    public Instructor createInstructor(@RequestBody Instructor instructor) {
        return schoolService.createInstructor(instructor);
    }



    @GetMapping("/instructors/search")
    public List<Instructor> findByName(@RequestParam String name) {
        return schoolService.findByName(name);
    }



    @GetMapping("/instructors/{id}")
    public Instructor getInstructor(@PathVariable Long id) {
        return schoolService.getInstructor(id);
    }



    @GetMapping("/courses/{id}")
    public Course getCourse(@PathVariable Long id) {
        return schoolService.getCourse(id);
    }



    @GetMapping("/instructors/{id}/courses")
    public List<Course> getCoursesByInstructor(@PathVariable Long id) {
        return schoolService.getCoursesByInstructor(id);
    }



    @PostMapping("/instructors/{id}/courses")
    public Course addCourseToInstructor(
            @PathVariable Long id,
            @RequestBody Course course) {

        return schoolService.addCourseToInstructor(id, course);
    }
}