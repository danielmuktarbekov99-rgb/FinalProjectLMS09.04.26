package service.serviceImpl;

import entity.Courses;
import entity.Students;
import repository.StudentsRepository;
import repository.repositoryimpl.StudentsRepositoryImpl;
import service.StudentsService;

import java.util.List;

public class StudentsServiceImpl implements StudentsService {
    StudentsRepository studentsRepository = new StudentsRepositoryImpl();

    @Override
    public void saveStudent(Students students) {
studentsRepository.saveStudent(students);
    }

    @Override
    public Students getStudentById(Long id) {
        return studentsRepository.getStudentById(id);
    }

    @Override
    public List<Students> getAllStudents() {
        return studentsRepository.getAllStudents();
    }

    @Override
    public void updateStudents(Long id, Students students) {
        studentsRepository.updateStudents(id, students);

    }

    @Override
    public void deleteStudent(Long id) {
studentsRepository.deleteStudent(id);
    }
//  2.Студентти курска кошкон озунчо методу болуусу керек
    @Override
    public void assignStudentToCourse(Long studentId, Long coursesId) {
        studentsRepository.assignStudentToCourse(studentId, coursesId);
    }
//  7. Студенттин бардык курстарын дагы чыгара алышыбыз керек
    @Override
    public List<Courses> getStudentCourses(Long studentId) {
        return studentsRepository.getStudentCourses(studentId);
    }
}
