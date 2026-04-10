package repository.repositoryimpl;

import config.HibernateConfig;
import entity.Courses;
import entity.Instructors;
import jakarta.persistence.EntityManager;
import repository.InstructorsRepository;

import java.util.List;

public class InstructorsRepositoryImpl implements InstructorsRepository {

    @Override
    public void saveInstructor(Instructors instructors) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();
        entityManager.persist(instructors);
        entityManager.getTransaction().commit();
        entityManager.close();

    }
    @Override
    public Instructors getInstructorById(Long id) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();
        Instructors instructors = entityManager.find(Instructors.class, id);
        entityManager.getTransaction().commit();

        return instructors;

    }
    @Override
    public List<Instructors> getAllInstructors() {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();
     List<Instructors> instructors = entityManager.createQuery("from instructors",Instructors.class).getResultList();
     entityManager.getTransaction().commit();
        return instructors ;
    }
    @Override
    public void updateInstructor(Long id, Instructors instructors) {
EntityManager entityManager = HibernateConfig.getEntityManager();
entityManager.getTransaction().begin();
Instructors instructor = entityManager.find(Instructors.class, id);
instructor.setFirstName(instructors.getFirstName());
instructor.setLastName(instructors.getLastName());
instructor.setEmail(instructors.getEmail());
instructor.setPhoneNumber(instructors.getPhoneNumber());
entityManager.getTransaction().commit();
entityManager.close();

    }
    @Override
    public void deleteInstructor(Long id) {
EntityManager entityManager = HibernateConfig.getEntityManager();
entityManager.getTransaction().begin();
Instructors instructor = entityManager.find(Instructors.class, id);
entityManager.remove(instructor);
entityManager.getTransaction().commit();
entityManager.close();
    }
 // 1.   Инструкторду тузуп анан курска беруу керек
    public void assignInstructorToCourse(Long instructorId, Long courseId) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();

        Instructors instructor = entityManager.find(Instructors.class,instructorId);
        Courses courses = entityManager.find(Courses.class, courseId);
        instructor.getCourses().add(courses);
        courses.getInstructors().add(instructor);
        entityManager.merge(instructor);

        entityManager.getTransaction().commit();
        entityManager.close();
    }
// 5. Инструктордун бардык курстарын ала алышыбыз керек
    @Override
    public List<Courses> getInstructorCourses(Long instructorId) {
EntityManager entityManager = HibernateConfig.getEntityManager();
entityManager.getTransaction().begin();
Instructors instructor = entityManager.find(Instructors.class,instructorId);
List<Courses> courses = instructor.getCourses();
entityManager.getTransaction().commit();
entityManager.close();
        EntityManager entityManager = HibernateConfig.getEntityManager();

//      1. Инструкторду id боюнча табып,анын курстарын кошо жүктөп алдым (JOIN FETCH)
        Instructors instructor = entityManager.createQuery(
                        "SELECT i FROM Instructors i LEFT JOIN FETCH i.courses WHERE i.id = :id", Instructors.class)
                .setParameter("id", instructorId)
                .getSingleResult();

        // 2. Инструктордон курстардын тизмесин алдым
        List<Courses> courses = instructor.getCourses();

        entityManager.close();
        return courses;
    }
}



