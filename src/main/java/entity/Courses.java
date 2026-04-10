package entity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "courses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Courses {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "courses_gen", sequenceName = "courses_seq", allocationSize = 1)
    private Long id;
    private String title;
    @Column(name = "date_of_start")
    private LocalDate dateOfStart;
    private String description;

    @ManyToMany(mappedBy = "courses") // "courses" - бул Instructor классындагы Listтин аты
    @ManyToMany(mappedBy = "courses") //courses - бул Instructor классындагы Listтин аты
    private List<Instructors> instructors;

    @ManyToMany
    @JoinTable(name = "student_courses",
            joinColumns = @JoinColumn(name = "course_id"),
            inverseJoinColumns = @JoinColumn(name = "student_id"))
    private List<Students> students;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private List<Lessons> lessons;


    public Courses(String title, LocalDate dateOfStart, String description) {
        this.title = title;
        this.dateOfStart = dateOfStart;
        this.description = description;
    }

    @Override
    public String toString() {
        return "Courses{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", dateOfStart=" + dateOfStart +
                ", description='" + description + '\'' +
                '}'; // Тизмелерди (instructors, lessons, students) алып салдым
    }
}



