package sg.nus.iss.javaspring.springboot9bdemo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity
@Table(name = "A")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 10,message = "Name must between 3 to 10 characters")
    public String username;
    @NotBlank(message = "You must enter password")
    @Size(min=5,message = "Password must longer than 5 characters")
    public String password;
    public User() {}
}
