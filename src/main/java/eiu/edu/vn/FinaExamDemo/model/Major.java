package eiu.edu.vn.FinaExamDemo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tbl_major")
public class Major {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // thiết lập key tự tăng

    @Column(columnDefinition = "VARCHAR(100)", nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    public Major(String name, String description) {
        this.name = name;
        this.description = description;
    }

    @OneToMany(mappedBy = "major", cascade = CascadeType.ALL)
    private List<Student> students = new ArrayList<>();

    //Bổ sung hàm xử lý thêm / xóa sinh viên
    public void addStudent(Student student){
        students.add(student);
        student.setMajor(this);
    }

    public void removeStudent(Student student){
        students.remove(student);
        student.setMajor(null);
    }
}
