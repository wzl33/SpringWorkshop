package sg.nus.iss.javaspring.spring11transaction.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
@Data
@Entity
public class Course {
@Id
@GeneratedValue(strategy= GenerationType.IDENTITY)
private int id;
private String code;
private String name;
private String description;
    public Course() {}
    public Course(String code, String name, String description) {}
}
