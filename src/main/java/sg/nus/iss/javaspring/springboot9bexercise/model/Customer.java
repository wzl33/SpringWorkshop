package sg.nus.iss.javaspring.springboot9bexercise.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;



@Entity
@Data
public class Customer {
@Id
@GeneratedValue(strategy= GenerationType.IDENTITY)
private int id;
@Size(min=2,max=20,message = "Name must be 2-30 characters long")
private String name;
@Email(message = "Enter current email")
@NotBlank(message = "Email is required")
private String email;
private String gender;

    public Customer() {}
    public Customer(String name, String email, String gender) {
    this.name = name;
    this.email = email;
    this.gender = gender;
    }
}
