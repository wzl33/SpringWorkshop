package sg.nus.iss.javaspring.springboot9aexercise.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import sg.nus.iss.javaspring.springboot9aexercise.model.User;
import sg.nus.iss.javaspring.springboot9aexercise.repository.UserRepository;
@Service
@Transactional
public class UsIntImplementation implements UserInterface {

    private static User  me = new User("wzl", "505317");
    @Override
  public User getUser(){
        return me;
    }
}


