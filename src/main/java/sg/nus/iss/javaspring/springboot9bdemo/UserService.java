package sg.nus.iss.javaspring.springboot9bdemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import sg.nus.iss.javaspring.springboot9bdemo.controller.UserController;

@Service
@Transactional
public class UserService {

}
