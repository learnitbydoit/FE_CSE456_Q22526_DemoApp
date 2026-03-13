package eiu.edu.vn.FinaExamDemo.service;

import eiu.edu.vn.FinaExamDemo.model.User;
import eiu.edu.vn.FinaExamDemo.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    UserRepo userRepo;

    //Hàm tìm một user thông qua username, phục vụ cho : login
    public User getUserByUsername(String username){
        return userRepo.findUserByUsernameIgnoreCase(username);
    }

    //Lưu user
    public void saveUser(User user){
        userRepo.save(user);
    }

}
