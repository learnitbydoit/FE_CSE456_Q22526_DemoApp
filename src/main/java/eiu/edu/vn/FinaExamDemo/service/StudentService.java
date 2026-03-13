package eiu.edu.vn.FinaExamDemo.service;

import eiu.edu.vn.FinaExamDemo.model.Student;
import eiu.edu.vn.FinaExamDemo.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
/* UI (V) <--> Controller (C) <-> Service [Đang ở đây] <--> Repo <--> Model(M) <--> Spring Data JPA <--> MySQL DB
* Các dịch vụ dùng trên sinh viên:
* - Lấy tất cả danh sách: getAllStudent()
* - Lưu sinh viên mới: saveStudent()
* - Tìm một sinh viên bằng id: getStudentById()*/

@Service //Có thể dùng từ chung chung là @Combonent
public class StudentService {
    @Autowired //Cần repo để thao tác trên model (db), tiêm vào bằng (field)
    private StudentRepo stdRepo;

    //Lấy danh sách sinh viên
    public List<Student> getAllStudent(){
        return stdRepo.findAll();
    }
    //Lưu sinh viên
    public void saveStudent(Student student){
        stdRepo.save(student);
    }


    //Lấy danh sách sinh viên theo tên
    //derived method in Spring JPA repository
    public List<Student> getStudentByName(String name){
        return stdRepo.findStudentsByNameContainingIgnoreCase(name);
    }

    //check student có chưa
    public boolean checkExistsStudentById(String id){
        return stdRepo.existsById(id);
    }
    public Student getStudentById(String id){
        return stdRepo.findById(id).orElse(null);
    }

    public void removeStudentById(String id) {
        stdRepo.deleteById(id);
    }
}
