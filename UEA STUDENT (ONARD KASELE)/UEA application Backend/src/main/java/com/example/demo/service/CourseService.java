package com.example.demo.service;

import com.example.demo.dto.CourseDTO;
import com.example.demo.dto.StudentDTO;
import com.example.demo.model.Course;
import com.example.demo.model.Student;
import com.example.demo.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    public List<CourseDTO> getAllCourses() {
        return courseRepository.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public CourseDTO getCourseById(Long id) {
        return courseRepository.findById(id).map(this::convertToDTO).orElse(null);
    }

    public CourseDTO createCourse(CourseDTO courseDTO) {
        Course course = convertToEntity(courseDTO);
        course = courseRepository.save(course);
        return convertToDTO(course);
    }

    public CourseDTO updateCourse(Long id, CourseDTO courseDTO) {
        Course course = convertToEntity(courseDTO);
        course.setId(id);
        course = courseRepository.save(course);
        return convertToDTO(course);
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    public List<StudentDTO> getStudentsByCourse(Long courseId) {
        Course course = courseRepository.findById(courseId).orElse(null);
        if (course != null) {
            return course.getStudents().stream().map(this::convertStudentToDTO).collect(Collectors.toList());
        }
        return null;
    }

    private CourseDTO convertToDTO(Course course) {
        CourseDTO courseDTO = new CourseDTO();
        courseDTO.setId(course.getId());
        courseDTO.setCode(course.getCode());
        courseDTO.setNom(course.getNom());
        courseDTO.setCredits(course.getCredits());
        courseDTO.setEnseignant(course.getEnseignant());
        return courseDTO;
    }

    private Course convertToEntity(CourseDTO courseDTO) {
        Course course = new Course();
        course.setId(courseDTO.getId());
        course.setCode(courseDTO.getCode());
        course.setNom(courseDTO.getNom());
        course.setCredits(courseDTO.getCredits());
        course.setEnseignant(courseDTO.getEnseignant());
        return course;
    }

    private StudentDTO convertStudentToDTO(Student student) {
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setId(student.getId());
        studentDTO.setNom(student.getNom());
        studentDTO.setPostNom(student.getPostNom());
        studentDTO.setMatricule(student.getMatricule());
        studentDTO.setFaculte(student.getFaculte());
        studentDTO.setEmail(student.getEmail());
        return studentDTO;
    }
}
