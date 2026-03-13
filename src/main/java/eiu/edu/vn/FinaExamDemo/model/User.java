package eiu.edu.vn.FinaExamDemo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tbl_user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false,columnDefinition = "VARCHAR(50)")
    private String username;

    //Todo: nghiên cứu thêm về HASH passwork
    @Column(columnDefinition = "VARCHAR(50)",nullable = false)
    private String password;

    @Column(nullable = false)
    private int role;

    public User(String username, String password, int role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }
}
