package edu.isgb.school.service;

import edu.isgb.school.entities.Course;
import edu.isgb.school.entities.Instructor;
import edu.isgb.school.entities.School;
import edu.isgb.school.entities.Student;
import edu.isgb.school.entities.Department;
import edu.isgb.school.repository.CourseRepository;
import edu.isgb.school.repository.InstructorRepository;
import edu.isgb.school.repository.SchoolRepository;
import edu.isgb.school.repository.StudentRepository;
import edu.isgb.school.repository.DepartmentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SchoolService {

    @Autowired
    private SchoolRepository schoolRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private InstructorRepository instructorRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private DepartmentRepository departmentRepository;


    // Créer School avec Students, Instructors, Departments
    public School createSchool(School school) {

        if (school.getStudents() != null) {
            school.getStudents().forEach(student -> student.setSchool(school));
        }

        if (school.getInstructors() != null) {
            school.getInstructors().forEach(instructor -> instructor.setSchool(school));
        }

        if (school.getDepartments() != null) {
            school.getDepartments().forEach(dept -> dept.setSchool(school));
        }

        return schoolRepository.save(school);
    }


    //  Get School by id
    public School getSchool(Long id) {
        return schoolRepository.findById(id).orElse(null);
    }


    //  Créer Student avec Address et School
    public Student createStudent(Student student) {

        if (student.getSchool() != null && student.getSchool().getId() != null) {
            School school = schoolRepository.findById(student.getSchool().getId())
                    .orElse(null);
            student.setSchool(school);
        }

        return studentRepository.save(student);
    }


    //  Lister tous les Students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }


    //  Créer Instructor avec courses
    public Instructor createInstructor(Instructor instructor) {

        if (instructor.getCourses() != null) {
            instructor.getCourses().forEach(course -> course.setInstructor(instructor));
        }

        return instructorRepository.save(instructor);
    }


    //  Lister Instructor par nom
    public List<Instructor> findByName(String name) {
        return instructorRepository.findByName(name);
    }


    //  Get Instructor by id
    public Instructor getInstructor(Long id) {
        return instructorRepository.findById(id).orElse(null);
    }


    //  Get Course by id
    public Course getCourse(Long id) {
        return courseRepository.findById(id).orElse(null);
    }


    //  Lister les Courses d’un Instructor
    public List<Course> getCoursesByInstructor(Long id) {
        Instructor instructor = getInstructor(id);
        return (instructor != null) ? instructor.getCourses() : null;
    }


    //  Ajouter Course à Instructor existant
    public Course addCourseToInstructor(Long instructorId, Course course) {

        Instructor instructor = getInstructor(instructorId);

        if (instructor != null) {
            course.setInstructor(instructor);
            return courseRepository.save(course);
        }

        return null;
    }

}