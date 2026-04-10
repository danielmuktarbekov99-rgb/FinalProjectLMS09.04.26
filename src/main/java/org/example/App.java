package org.example;
import config.HibernateConfig;
import entity.Courses;
import entity.Instructors;
import entity.Lessons;
import entity.Students;
import service.CoursesService;
import service.InstructorsService;
import service.LessonsService;
import service.StudentsService;
import service.serviceImpl.CoursesServiceImpl;
import service.serviceImpl.InstructorsServiceImpl;
import service.serviceImpl.LessonsServiceImpl;
import service.serviceImpl.StudentsServiceImpl;
import java.time.LocalDate;

public class App {
    public static void main(String[] args) {

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~Course~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
////      CRUD                 COURSE
        CoursesService coursesService = new CoursesServiceImpl();
//        coursesService.saveCourse(new Courses("Java", LocalDate.of(2021,10,30),"Backend боюнча"));
//        coursesService.getCourseById(1L);
//        coursesService.getAllCourses();
//        coursesService.updateCourse(1L,new Courses("JS", LocalDate.of(2007,10,30),"Frontend"));
//        coursesService.deleteCourse(1L);
////      3.  Курска инструкторду берген(assign) метод болсун
        coursesService.assignCourseToInstructor(1L,1L);
    //    coursesService.assignCourseToInstructor(1L,1L);

//        6.  Курстун сабактарын, студенттерин чыгарган метод болсун
//        coursesService.getCourseLessonsAndStudents(1L);
        //    coursesService.assignCourseToInstructor(1L,1L);
//       6.  Курстун сабактарын, студенттерин чыгарган метод болсун
//       coursesService.getCourseLessonsAndStudents(1L);

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~Instructors~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
////      CRUD               INSTRUCTORS
        InstructorsService instructorsService = new InstructorsServiceImpl();
//        instructorsService.saveInstructor(new Instructors("Aizat","Duisheeva","aizat@gmail.com","+996 776 32 85 85"));
//        instructorsService.getInstructorById(1L);
//        instructorsService.getAllInstructors();
//        instructorsService.updateInstructor(1L,new Instructors("Munar","Toktobaev","munar@gmail.com","+996 776 32 85 95"));
//        instructorsService.deleteInstructor(1L);
////      1.Инструкторду тузуп анан курска беруу керек
//       instructorsService.assignInstructorToCourse(1L,1L);
//        instructorsService.assignInstructorToCourse(1L,1L);
////      5. Инструктордун бардык курстарын ала алышыбыз керек
//        5. Инструктордун бардык курстарын ала алышыбыз керек
  //   System.out.println( instructorsService.getInstructorCourses(1L));
//
//
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~LESSONS~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
////      CRUD               LESSONS
        LessonsService lessonsService = new LessonsServiceImpl();
//        lessonsService.saveLesson(new Lessons("SMM", LocalDate.of(2021,10,30),"CLASS"));
//        lessonsService.getLessonById(1L);
//        lessonsService.getAllLessons();
//        lessonsService.updateLesson(1L,new Lessons("ENGLISH", LocalDate.of(2018,10,30),"Translation"));
//        lessonsService.deleteLesson(1L);
////      4.Сабак жуктоп жатканда кайсы курска тиешелуу экенин беришибиз керек
//      4.Сабак жуктоп жатканда кайсы курска тиешелуу экенин беришибиз керек
//        Lessons[] newLesson = {new Lessons("Hibernate Many-to-One", LocalDate.of(
//                2026, 4, 9), "СВЯЗЫ")};
//        for (Lessons lesson : newLesson) {
//            lessonsService.saveLesson(1L, lesson);
//        Lessons newLesson = new Lessons();
//        newLesson.setTitle("Hibernate Many-to-One");
//        newLesson.setPublishedDate(LocalDate.of(2026, 4, 9));
//        newLesson.setDescription("СВЯЗЫ");
//        newLesson.setDescription("Бул жерде сабактын мазмуну жазылат...");
//        lessonsService.saveLesson(1L, newLesson);
////
//
//
//        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~STUDENT~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~STUDENT~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
////      CRUD                STUDENT
            StudentsService studentsService = new StudentsServiceImpl();
//        studentsService.saveStudent(new Students("Daniel","Abdykayimov","daniel@gmail.com","0776328505"));
//        studentsService.getStudentById(1L);
//        studentsService.getAllStudents();
//        studentsService.updateStudents(1L,new Students("Raatbek","Orozov","raatbek@gmail.com","996777665544"));
//        studentsService.deleteStudent(1L);
////      2. Студентти курска кошкон озунчо методу болуусу керек
// studentsService.assignStudentToCourse(1L,1L);
//        7. Студенттин бардык курстарын дагы чыгара алышыбыз керек
        System.out.println(studentsService.getStudentCourses(1L));
//
//
//

//        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~CONFIG~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
//            System.out.println(HibernateConfig.getEntityManager());

        }
    }



