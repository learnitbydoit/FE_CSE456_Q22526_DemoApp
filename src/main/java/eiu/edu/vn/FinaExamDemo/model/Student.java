package eiu.edu.vn.FinaExamDemo.model;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tbl_student")

/* Tự động ghi nhật ký: Giúp tự động ghi nhận các thông số:
* @Create , @CreatedDate, @CreatedBy ,@LastModifiedBy
* Lưu ý phải khai báo trên main application: @EnableJpaAuditing*/
@EntityListeners(AuditingEntityListener.class)

public class Student {
    @Id
    @Column(columnDefinition = "CHAR(5)")
    //Validation
    @NotNull(message = "ID can not be null!")
    @Size(min=5,max=5,message = "ID must be 5 characters.")
    private String id;

    @Column(columnDefinition = "VARCHAR(100)",nullable = false)
    //Validation
    @NotNull(message = "Name can not be null!")
    @Size(min=5, max=100, message = "Length of name is must be between 5 and 100.")
    //Todo: Họ tên phải viết hoa đầu từ. Dùng @Pattern
    private String name;

    @Column(nullable = false)
    @Min(value = 1999, message = "Age must be from 17.")
    @Max(value = 2009,message = "Age must be less than and equal to 27.")
    @NotNull(message = "Yob can not be null.")
    private int yob;

    @Column(nullable = false)
    @Min(value = 0,message = "GPA must be grater than or equal to 0.")
    @Max(value = 4, message = "GPA must be less than or equal to 4.")
    private double gpa;

    //Khai báo thông tin kết nối bảng theo Uni-directional ManyToOne
    /*cascade = CascadeType.ALL: Nếu để thuộc tính này, mỗi lần thêm, sửa
        student thì sẽ tự động cập nhật các thông tin của Major*/
    @ManyToOne()
    @JoinColumn(name = "major_id") //Đặt tên cột khi lưu xuống bảng
    private Major major;

    //Tự dộng ghi nhận ngày tạo
    @CreatedDate
    private LocalDateTime createDate;

    //Tự dộng ghi nhận ngày cập nhật
    @LastModifiedDate
    private LocalDateTime updateDate;

    //Bổ sung thêm một Constructor không có major

    public Student(String id, String name, int yob, double gpa, Major major) {
        this.id = id;
        this.name = name;
        this.yob = yob;
        this.gpa = gpa;
        this.major = major;
    }
}
