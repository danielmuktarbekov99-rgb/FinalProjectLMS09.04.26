package repository;

import entity.Courses;
import entity.Students;

import java.util.List;

public interface StudentsRepository {

    void saveStudent(Students students);

    Students getStudentById(Long id);

    List<Students> getAllStudents();

    void updateStudents(Long id, Students students);

    void deleteStudent(Long id);


    //  2.Студентти курска кошкон озунчо методу болуусу керек
    void assignStudentToCourse(Long studentId, Long coursesId);

    //  7. Студенттин бардык курстарын дагы чыгара алышыбыз керек
    List<Courses> getStudentCourses(Long studentId);

}
