package service;

import entity.Lessons;

import java.util.List;

public interface LessonsService {

    void saveLesson(Lessons lessons);
    Lessons getLessonById(Long id);
    List<Lessons> getAllLessons();
    void updateLesson(Long id,Lessons lessons);
    void deleteLesson(Long id);
//  4. Сабак жуктоп жатканда кайсы курска тиешелуу экенин беришибиз керек
    void saveLesson(Long courseId, Lessons lesson);

}
