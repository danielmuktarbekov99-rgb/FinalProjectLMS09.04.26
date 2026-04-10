package repository.repositoryimpl;

import config.HibernateConfig;
import entity.Courses;
import entity.Lessons;
import jakarta.persistence.EntityManager;
import repository.LessonsRepository;

import java.util.List;

public class LessonsRepositoryImpl implements LessonsRepository {


    @Override
    public void saveLesson(Lessons lessons) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();
        entityManager.persist(lessons);
        entityManager.getTransaction().commit();
        entityManager.close();

    }

    @Override
    public Lessons getLessonById(Long id) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();
        Lessons lessons = entityManager.find(Lessons.class, id);
        entityManager.getTransaction().commit();

        return lessons;
    }

    @Override
    public List<Lessons> getAllLessons() {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();
        List<Lessons> lessons = entityManager.createQuery("from lessons",Lessons.class).getResultList();
        entityManager.getTransaction().commit();
        return lessons;

    }
    @Override
    public void updateLesson(Long id, Lessons lessons) {
EntityManager entityManager = HibernateConfig.getEntityManager();
entityManager.getTransaction().begin();
Lessons lessons1 = entityManager.find(Lessons.class, id);
lessons1.setTitle(lessons.getTitle());
lessons1.setPublishedDate(lessons.getPublishedDate());
lessons1.setDescription(lessons.getDescription());
entityManager.getTransaction().commit();
entityManager.close();

    }

    @Override
    public void deleteLesson(Long id) {
EntityManager entityManager = HibernateConfig.getEntityManager();
entityManager.getTransaction().begin();
Lessons lessons = entityManager.find(Lessons.class, id);
entityManager.remove(lessons);
entityManager.getTransaction().commit();
entityManager.close();

    }
//  4. Сабак жуктоп жатканда кайсы курска тиешелуу экенин беришибиз керек
    public void saveLesson(Long courseId, Lessons lesson) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
            entityManager.getTransaction().begin();
            Courses course = entityManager.find(Courses.class, courseId);
            lesson.setCourse(course);
            entityManager.persist(lesson);
            entityManager.getTransaction().commit();
           entityManager.close();


    }

}