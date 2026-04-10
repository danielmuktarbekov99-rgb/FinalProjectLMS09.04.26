package repository.repositoryimpl;

import config.HibernateConfig;
import entity.Courses;
import entity.Students;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import repository.StudentsRepository;

import java.util.List;

public class StudentsRepositoryImpl implements StudentsRepository {


    @Override
    public void saveStudent(Students students) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();
        entityManager.persist(students);
        entityManager.getTransaction().commit();
        entityManager.close();

    }

    @Override
    public Students getStudentById(Long id) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();
        Students students = entityManager.find(Students.class, id);
        entityManager.getTransaction().commit();

        return students;
    }

    @Override
    public List<Students> getAllStudents() {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();
        List<Students> students= entityManager.createQuery("from Students s", Students.class).getResultList();
        entityManager.getTransaction().commit();

        return students;

    }

    @Override
    public void updateStudents(Long id, Students students) {
EntityManager entityManager = HibernateConfig.getEntityManager();
entityManager.getTransaction().begin();
Students students1 = entityManager.find(Students.class, id);
students1.setFirstName(students.getFirstName());
students1.setLastName(students.getLastName());
students1.setEmail(students.getEmail());
students1.setPhoneNumber(students.getPhoneNumber());
entityManager.getTransaction().commit();
entityManager.close();
    }

    @Override
    public void deleteStudent(Long id) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();
        Students students1 = entityManager.find(Students.class, id);
        entityManager.remove(students1);
        entityManager.getTransaction().commit();
        entityManager.close();
    }

//  2. Студентти курска кошкон озунчо методу болуусу керек
    public void assignStudentToCourse(Long studentId, Long coursesId) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        entityManager.getTransaction().begin();
        Students students1 = entityManager.find(Students.class, studentId);
        Courses courses = entityManager.find(Courses.class, coursesId);
        students1.getCourses().add(courses);
        courses.getStudents().add(students1);
        entityManager.getTransaction().commit();
        entityManager.close();
    }

//      7. Студенттин бардык курстарын дагы чыгара алышыбыз керек
    public List<Courses> getStudentCourses(Long studentId) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        Students student = entityManager.createQuery(
                        "SELECT s FROM Students s LEFT JOIN FETCH s.courses WHERE s.id = :id", Students.class)
                .setParameter("id", studentId)
                .getSingleResult();

        return student.getCourses();




    }
}
