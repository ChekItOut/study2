package pard.server.com.study2.cart;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cart")
public class CartController {
    private final CartRepository cartRepository;

    //create = userService에서 cartService의 생성 메소드 호출. 계정 생성과 동시에 장바구니생성을 구현

    //Read, Update, Delete 모두 cartItem에서 제어.
}
