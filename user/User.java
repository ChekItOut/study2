package pard.server.com.study2.user;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "userId")
    private Long userId;

    @Column(name = "userName")
    private String userName;

    @Column(name = "userEmail")
    private String userEmail;

    @Column(name = "userAdderss")
    private String userAdderss;

    @Column(name = "userAge")
    private Long userAge;

    public void updateUser(UserReq userReq){
        this.userName = userReq.getUserName();
        this.userEmail = userReq.getUserEmail();
        this.userAdderss = userReq.getUserAddress();
        this.userAge = userReq.getUserAge();
    }
}
