package pard.server.com.study2.cart;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;

    //userService에 의해 호출된다.
    public void createCart(Long userId){ //유저가 생성되면 해당 유저에 맞는 장바구니 생성
        Cart cart = Cart.builder()
                .userId(userId)
                .build();
        cartRepository.save(cart);
    }
}
