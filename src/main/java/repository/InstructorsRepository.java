package repository;

import entity.Courses;
import entity.Instructors;

import java.util.List;

public interface InstructorsRepository {

    void saveInstructor(Instructors instructors);
    Instructors getInstructorById(Long id);
    List<Instructors> getAllInstructors();
    void updateInstructor(Long id, Instructors instructors);
    void deleteInstructor(Long id);
//  1.Инструкторду тузуп анан курска беруу керек
    void assignInstructorToCourse(Long instructorId, Long courseId);
//  5.Инструктордун бардык курстарын ала алышыбыз керек
    List<Courses> getInstructorCourses(Long instructorId);
}
