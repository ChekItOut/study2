package pard.server.com.study2.user;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {
    final UserService userService;

    @PostMapping("") //계정 생성
    public String createUser(@RequestBody UserReq userReq){
        userService.createUser(userReq);
        return "계정생성 완료";
    }

    @GetMapping("/{userId}") //해당 id의 유저의 이름, 이멜, 주소, 나이를 담은 DTO리턴
    public UserRes.UserRes1 getUser(@PathVariable Long userId){
        return userService.getUserInfo(userId);
    }

    @GetMapping("findAll") // 모든 계정의 id와 이름을 dTO로 리턴
    public List<UserRes.UserRes2> findAll(){
        return userService.findAll();
    }

    @PatchMapping("/{userId}") //해당 계정의 정보 변경
    public String updateUser(@PathVariable Long userId, @RequestBody UserReq userReq){ //변경할 계정 id, 바뀐 정보 입력
        userService.updateUser(userId, userReq);
        return "정보 변경 완료";
    }

    @DeleteMapping("/{userId}") //해당 계정 삭제
    public String deleteUser(@PathVariable Long userId){
        userService.deleteUser(userId);
        return "삭제 완료";
    }
}
