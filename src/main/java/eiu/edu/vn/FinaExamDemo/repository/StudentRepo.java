package eiu.edu.vn.FinaExamDemo.repository;

import eiu.edu.vn.FinaExamDemo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/* UI (V) <--> Controller (C) <-> Service <--> Repo [Đang ở đây] <--> Model(M) <--> Spring Data JPA <--> MySQL DB
* Trong spring data JPA có sẳn các hàm tự sinh, chúng ta chỉ cần kế thừa và sử dụng. Bằng cách đưa vào tên entity và kiểu dữ liệu của khóa chính.
* keyword: derived query in spring data jpa
* */
@Repository //@Combonent
public interface StudentRepo extends JpaRepository<Student,String> {

    List<Student> findStudentsByNameContainingIgnoreCase(String name);
    //Không cần code, có sẳn chỉ qua service gọi và xài
}
