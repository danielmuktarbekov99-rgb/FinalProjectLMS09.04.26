package entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "instructors")
@Getter
@Setter
@NoArgsConstructor
public class Instructors {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "instructors_gen",sequenceName = "instructors_seq",allocationSize=1)
    private Long id;
    @Column(name = "first_name")
private String firstName;
    @Column(name = "last_name")
private String lastName;
private String email;
@Column(name = "phone_number")
private String phoneNumber;

    @ManyToMany
    @JoinTable(
            name = "course_instructor", // Таблицанын аты
            joinColumns = @JoinColumn(name = "instructor_id"), // Өзүнүн IDси
            inverseJoinColumns = @JoinColumn(name = "course_id") // Тиги тараптын IDси
    )
    private List<Courses> courses;

    public Instructors(String firstName, String lastName, String email, String phoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }
    @Override
    public String toString() {
        return "Instructors{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';   // Тизмени (courses) алып салдым
    }

}
