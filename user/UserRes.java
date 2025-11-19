package pard.server.com.study2.user;

import lombok.*;

public class UserRes {
    @Getter
    @Setter
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class UserRes1{
        private String userName;
        private String userEmail;
        private String userAddress;
        private Long userAge;
    }

    @Getter
    @Setter
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class UserRes2{
        private Long userId;
        private String userName;
    }
}
