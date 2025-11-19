package pard.server.com.study2.user;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserReq {
    private String userName;
    private String userEmail;
    private String userAddress;
    private Long userAge;
}
