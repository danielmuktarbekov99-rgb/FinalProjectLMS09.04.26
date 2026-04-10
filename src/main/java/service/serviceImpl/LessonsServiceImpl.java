package service.serviceImpl;

import entity.Lessons;
import repository.LessonsRepository;
import repository.repositoryimpl.LessonsRepositoryImpl;
import service.LessonsService;

import java.util.List;

public class LessonsServiceImpl implements LessonsService {
    LessonsRepository lessonsRepository = new LessonsRepositoryImpl();

    @Override
    public void saveLesson(Lessons lessons) {
lessonsRepository.saveLesson(lessons);

    }
    @Override
    public Lessons getLessonById(Long id) {
        return lessonsRepository.getLessonById(id);
    }

    @Override
    public List<Lessons> getAllLessons() {
        return lessonsRepository.getAllLessons();
    }

    @Override
    public void updateLesson(Long id, Lessons lessons) {
lessonsRepository.updateLesson(id, lessons);

    }

    @Override
    public void deleteLesson(Long id) {
lessonsRepository.deleteLesson(id);

    }

//  4. Сабак жуктоп жатканда кайсы курска тиешелуу экенин беришибиз керек
    @Override
    public void saveLesson(Long courseId, Lessons lesson) {
        lessonsRepository.saveLesson(courseId, lesson);
    }
}
