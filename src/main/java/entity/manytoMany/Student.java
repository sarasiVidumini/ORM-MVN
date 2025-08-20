package entity.manytoMany;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "student_table")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString



public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToMany(mappedBy = "student")
    private List<Course> courses;
}
