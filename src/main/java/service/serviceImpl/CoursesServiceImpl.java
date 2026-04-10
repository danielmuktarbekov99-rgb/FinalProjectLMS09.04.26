package service.serviceImpl;

import entity.Courses;
import repository.CoursesRepository;
import repository.repositoryimpl.CoursesRepositoryImpl;
import service.CoursesService;

import java.util.List;

public class CoursesServiceImpl implements CoursesService {

    CoursesRepository coursesRepository = new CoursesRepositoryImpl();

    @Override
    public void saveCourse(Courses course) {
    coursesRepository.saveCourse(course);

    }

    @Override
    public Courses getCourseById(Long id) {
        return coursesRepository.getCourseById(id);
    }

    @Override
    public List<Courses> getAllCourses() {
        return coursesRepository.getAllCourses();
    }

    @Override
    public void updateCourse(Long id, Courses course) {
        coursesRepository.updateCourse(id, course);

    }

    @Override
    public void deleteCourse(Long id) {
coursesRepository.deleteCourse(id);
    }
// 3.Курска инструкторду берген(assign) метод болсун
    @Override
    public void assignCourseToInstructor(Long courseId, Long instructorId) {
        coursesRepository.assignCourseToInstructor(courseId, instructorId);
    }
//  6.  Курстун сабактарын, студенттерин чыгарган метод болсун
    @Override
    public void getCourseLessonsAndStudents(Long courseId) {
        coursesRepository.getCourseLessonsAndStudents(courseId);
    }

}

