package sg.nus.iss.javaspring.springboot9aworkshop.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Todo {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String id;
    private String Todo;
    private List<String> todos = new ArrayList<>();

}
