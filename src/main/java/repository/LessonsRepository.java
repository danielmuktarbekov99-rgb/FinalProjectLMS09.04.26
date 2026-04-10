package repository;

import entity.Courses;
import entity.Lessons;

import java.util.List;

public interface LessonsRepository {

    void saveLesson(Lessons lessons);
    Lessons getLessonById(Long id);
    List<Lessons> getAllLessons();
    void updateLesson(Long id,Lessons lessons);
    void deleteLesson(Long id);
//  4. Сабак жуктоп жатканда кайсы курска тиешелуу экенин беришибиз керек
    void saveLesson(Long courseId, Lessons lesson);

}
