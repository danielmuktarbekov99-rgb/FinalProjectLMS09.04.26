package repository.repositoryimpl;

import config.HibernateConfig;
import entity.Courses;
import entity.Instructors;
import entity.Lessons;
import entity.Students;
import jakarta.persistence.EntityManager;
import repository.CoursesRepository;

import java.util.List;

public class CoursesRepositoryImpl implements CoursesRepository {

    @Override
    public void saveCourse(Courses course) {
EntityManager entityManager = HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();
        entityManager.persist(course);
        entityManager.getTransaction().commit();
        entityManager.close();

    }
    @Override
    public Courses getCourseById(Long id) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();
        Courses course = entityManager.find(Courses.class, id);
        entityManager.getTransaction().commit();

        return course;
    }

    @Override
    public List<Courses> getAllCourses() {
EntityManager entityManager = HibernateConfig.getEntityManager();
entityManager.getTransaction().begin();
List<Courses> courses = entityManager.createQuery("from Courses", Courses.class).getResultList();
entityManager.getTransaction().commit();
return courses;
    }

    @Override
    public void updateCourse(Long id, Courses course) {
EntityManager entityManager = HibernateConfig.getEntityManager();
entityManager.getTransaction().begin();
Courses course1 = entityManager.find(Courses.class, id);
course1.setTitle(course.getTitle());
course1.setDateOfStart(course.getDateOfStart());
course1.setDescription(course.getDescription());
entityManager.getTransaction().commit();
entityManager.close();
    }

    @Override
    public void deleteCourse(Long id) {
EntityManager entityManager = HibernateConfig.getEntityManager();
entityManager.getTransaction().begin();
Courses course = entityManager.find(Courses.class, id);
entityManager.remove(course);
entityManager.getTransaction().commit();
entityManager.close();

    }

// 3.  Курска инструкторду берген(assign) метод болсун
public void assignCourseToInstructor(Long courseId, Long instructorId) {
    EntityManager entityManager = HibernateConfig.getEntityManager();
    entityManager.getTransaction().begin();
    Courses course = entityManager.find(Courses.class, courseId);
    Instructors instructor = entityManager.find(Instructors.class, instructorId);
    course.getInstructors().add(instructor);
    instructor.getCourses().add(course);
    entityManager.merge(course);
    entityManager.merge(instructor);
    entityManager.getTransaction().commit();
    entityManager.close();


}
//   6. Курстун сабактарын, студенттерин чыгарган метод болсун
        @Override
        public void getCourseLessonsAndStudents(Long courseId) {
            EntityManager entityManager = HibernateConfig.getEntityManager();
            Courses course = entityManager.find(Courses.class, courseId);

            if (course != null) {
                System.out.println("Курстун аты: " + course.getTitle());
                System.out.println("Course name: " + course.getTitle());

                System.out.println("САБАКТАРЫ:");
                System.out.println("Lessons:");
                for (Lessons l : course.getLessons()) {
                    System.out.println(" - " + l.getTitle());
                }

                System.out.println("СТУДЕНТТЕРИ:");
                System.out.println("Students:");
                for (Students s : course.getStudents()) {
                    System.out.println("- " + s.getFirstName());
                }
            } else {
                System.out.println("Курс табылган жок!");
                System.out.println("Course not found!");
            }
            entityManager.close();
        }
}





