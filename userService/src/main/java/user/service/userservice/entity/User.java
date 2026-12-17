package user.service.userservice.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
   // @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private String userId;
    @Column(name ="NAME",length = 30)
    private String name;
    @Column(name="EMAIL")
    private String email;
    @Column(name="ABOUT")
    private String about;
     @Transient
    private List<Rating> rating = new ArrayList<>();

    // Getters and Setters (or use Lombok @Data)
}
