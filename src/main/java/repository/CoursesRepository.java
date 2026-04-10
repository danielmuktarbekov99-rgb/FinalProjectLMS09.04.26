package repository;

import entity.Courses;

import java.util.List;

public interface CoursesRepository {

    void saveCourse(Courses course);
    Courses getCourseById(Long id);
    List<Courses> getAllCourses();
    void updateCourse(Long id,Courses course);
    void deleteCourse(Long id);
//  3.  Курска инструкторду берген(assign) метод болсун
    void assignCourseToInstructor(Long courseId, Long instructorId);
//  6.  Курстун сабактарын, студенттерин чыгарган метод болсун
    void getCourseLessonsAndStudents(Long courseId);


}
