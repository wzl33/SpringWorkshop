package sg.nus.iss.javaspring.springboot6exercise.model;
import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
public class Customer {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private int id;
private String name;
private String handPhoneNumber;
private String address;

public Customer() {}
    public Customer( String name, String handPhoneNumber, String address) {
    this.name = name;
    this.handPhoneNumber = handPhoneNumber;
    this.address = address;
    }
}
