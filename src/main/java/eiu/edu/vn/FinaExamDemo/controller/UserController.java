package eiu.edu.vn.FinaExamDemo.controller;

import eiu.edu.vn.FinaExamDemo.model.User;
import eiu.edu.vn.FinaExamDemo.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class UserController {
    @Autowired
    UserService userService;

    @PostMapping("/auth")
    public String doLogin(@ModelAttribute User user, HttpSession ses, RedirectAttributes redAttr){
        User loginUser = userService.getUserByUsername(user.getUsername());
        /* Các trường hợp có thể xảy ra:
        * 1. loginUser = null : Sai username => sai thông tin
        * 2. loginUser <> null: Đúng username => check password:
        * 2.1 password sai -> thông báo sai thông tin
        * 2.2 password đúng => check role
        * 2.2.1 Role 1,2 : hiển thị danh sách sinh viên
        * 2.2.2 Role 3 : hiển thị thông tin của sinh viên (chưa làm được)*/
        if(loginUser == null){
            redAttr.addFlashAttribute("errLogin","Username or password is incorrect.");
            redAttr.addFlashAttribute("username",user.getUsername());
            return "redirect:/login";
        }
        //Xuống được đây là username đúng, so tiếp password
        if(!loginUser.getPassword().equals(user.getPassword())){
            redAttr.addFlashAttribute("errLogin","Username or password is incorrect.");
            redAttr.addFlashAttribute("username",user.getUsername());
            return "redirect:/login";
        }
        //Xuống được đây là đúng username và password. Ghi user vào session để giữ lại trạng thái đăng nhập qua nhiều trang. Chuyển đến trang danh sách sinh viên
        ses.setAttribute("user",loginUser);
        if(loginUser.getRole() == 1 || loginUser.getRole() == 2){
            return "redirect:/students";
        }
        return  "redirect:/students";
    }

}
