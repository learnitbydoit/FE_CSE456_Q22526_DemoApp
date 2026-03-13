package eiu.edu.vn.FinaExamDemo.config;

import eiu.edu.vn.FinaExamDemo.model.Major;
import eiu.edu.vn.FinaExamDemo.model.Student;
import eiu.edu.vn.FinaExamDemo.model.User;
import eiu.edu.vn.FinaExamDemo.service.MajorService;
import eiu.edu.vn.FinaExamDemo.service.StudentService;
import eiu.edu.vn.FinaExamDemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/* Class này để làm gì:
 * new các model
 * gọi service lưu data xuống DB (sample data cho sẳn trong file...word)
 * Tự chạy khi project load*/
@Component
public class DataInitialization implements CommandLineRunner {
    //Tiêm các dependencies cần thiết

    @Autowired
    StudentService studentService;

    @Autowired
    UserService userService;

    @Autowired
    MajorService majorService;

    @Override
    public void run(String... args) throws Exception {
        //Tạo mới major
        Major se = new Major("Software Engineering", "Software development and system design");
        Major is = new Major("Information Systems", "Business information systems and databases");
        Major ai = new Major("Artificial Intelligence", "Machine learning and intelligent systems");
        Major cs = new Major("Cyber Security", "Network and information security");

        //Tạo sinh viên
        List<Student> students = List.of(
                new Student ("SE001", "Nguyen Minh Anh", 2003, 3.45, se),
                new Student ("SE002", "Tran Hoang Nam", 2002, 3.10, se),
                new Student ("SE003", "Le Thu Ha", 2003, 3.70, se),
                new Student ("SE004", "Pham Duc Long", 2002, 2.95, cs),
                new Student ("AI001", "Vo Thanh Binh", 2003, 3.20, ai),
                new Student ("AI002", "Do Ngoc Anh", 2004, 3.85, ai),
                new Student ("AI003", "Bui Gia Huy", 2003, 3.60, ai),
                new Student ("AI004", "Nguyen Khanh Linh", 2004, 3.90, is),
                new Student ("IS001", "Tran Quoc Bao", 2003, 3.15, is),
                new Student ("IS002", "Le Hoang Phuc", 2002, 2.88, is)
);
        //Add student vào danh sách sinh viên của major
        for (Major m : List.of(se,is,ai,cs)) {
            for (Student s : students) {
                if(s.getMajor().equals(m)){
                    m.addStudent(s);
                }
            }
        }

        //Lưu tất cả major trước
        for (Major m : List.of(se,is,ai,cs)) {
            majorService.saveMajor(m);
        }

        //Lưu sinh viên sau
/*        for (Student student : students) {
            studentService.saveStudent(student);
        }*/
        //Tạo user
        List<User> users = List.of(
                new User ("admin", "admin123",1),
                new User ("staff01", "staff123",2),
                new User ("staff02", "staff123",2),
                new User ("student01", "student123",3)
        );
        //Gọi service lưu user
        for (User user : users) {
            userService.saveUser(user);
        }
    }
}
