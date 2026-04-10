package entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "lessons")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor

public class Lessons {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "lessons_gen",sequenceName = "lessons_seq",allocationSize = 1)
    private Long Id;
    private String title;
    @Column(name = "publisher_date")
    private LocalDate publishedDate;
    private String description;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Courses course;

    public Lessons(String title, LocalDate publishedDate, String description) {
        this.title = title;
        this.publishedDate = publishedDate;
        this.description = description;
    }

    public Lessons(String title, LocalDate publishedDate, String description, Courses course) {
        this.title = title;
        this.publishedDate = publishedDate;
        this.description = description;
        this.course = course;
    }
}
