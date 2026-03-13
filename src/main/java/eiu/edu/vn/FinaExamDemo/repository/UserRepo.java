package eiu.edu.vn.FinaExamDemo.repository;

import eiu.edu.vn.FinaExamDemo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Integer> {
    //Hàm này chứa có trong danh sách hàm tạo sẵn của JpaRepo, nên mình khai báo prototype để Jparepo định nghĩa giúp.
    User findUserByUsernameIgnoreCase(String username);
    //Dùng hàm Built-in
}
