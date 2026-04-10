package service.serviceImpl;

import entity.Courses;
import entity.Instructors;
import repository.InstructorsRepository;
import repository.repositoryimpl.InstructorsRepositoryImpl;
import service.InstructorsService;

import java.util.List;

public class InstructorsServiceImpl implements InstructorsService {

    InstructorsRepository instructorsRepository = new InstructorsRepositoryImpl();

    @Override
    public void saveInstructor(Instructors instructors) {
        instructorsRepository.saveInstructor(instructors);

    }

    @Override
    public Instructors getInstructorById(Long id) {
        return instructorsRepository.getInstructorById(id);
    }

    @Override
    public List<Instructors> getAllInstructors() {
        return instructorsRepository.getAllInstructors();
    }

    @Override
    public void updateInstructor(Long id, Instructors instructors) {
        instructorsRepository.updateInstructor(id, instructors);
    }

    @Override
    public void deleteInstructor(Long id) {
        instructorsRepository.deleteInstructor(id);
    }
//  1.Инструкторду тузуп анан курска беруу керек
    @Override
    public void assignInstructorToCourse(Long instructorId, Long courseId) {
        instructorsRepository.assignInstructorToCourse(instructorId, courseId);
    }
    //  5.Инструктордун бардык курстарын ала алышыбыз керек
    @Override
    public List<Courses> getInstructorCourses(Long instructorId) {
        return instructorsRepository.getInstructorCourses(instructorId);
    }


}
