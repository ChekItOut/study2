package pard.server.com.study2.user;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pard.server.com.study2.OrderList.OrderListService;
import pard.server.com.study2.cart.Cart;
import pard.server.com.study2.cart.CartRepository;
import pard.server.com.study2.cart.CartService;
import pard.server.com.study2.cartItem.CartItemRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    final UserRepository userRepository;
    final CartItemRepository cartItemRepository;
    final CartRepository cartRepository;
    final CartService cartService; //계정 생성과 동시에 계정의 장바구니 생성을 위한 서비스
    final OrderListService orderListService;

    public void createUser(UserReq userReq){ //dto를 엔티티로 변환후 리포에 저장
        User user = User.builder()
                .userName(userReq.getUserName())
                .userEmail(userReq.getUserEmail())
                .userAdderss(userReq.getUserAddress())
                .userAge(userReq.getUserAge())
                .build();
        userRepository.save(user);

        cartService.createCart(user.getUserId()); //유저 생성과 동시에 계정의 장바구니 생성
        orderListService.createOrderList(user.getUserId()); //유저 생성과 동시에 계정의 주문 목록 생성
    }

    public UserRes.UserRes1 getUserInfo(Long userId){
        User user = userRepository.findById(userId) // 해당 아이디를 가진 계정 찾기
                .orElseThrow(()->new RuntimeException("User Not Found"));

        return UserRes.UserRes1.builder() //dto로 변환 후 리턴
                .userName(user.getUserName())
                .userEmail(user.getUserEmail())
                .userAddress(user.getUserAdderss())
                .userAge(user.getUserAge())
                .build();
    }

    public List<UserRes.UserRes2> findAll(){//존재하는 모든 계정의 id와 이름만 담은 DTO로 리턴
        List<UserRes.UserRes2> userList = new ArrayList<>();

        userRepository.findAll().forEach(user ->{
            UserRes.UserRes2 userRes2 = UserRes.UserRes2.builder()
                    .userId(user.getUserId())
                    .userName(user.getUserName())
                    .build();
            userList.add(userRes2);
        });
        return userList;
    }

    @Transactional
    public void updateUser(Long userId, UserReq userReq){
        User user = userRepository.findById(userId) //받은 ID로 바꿀 계정 찾기
                .orElseThrow(()->new RuntimeException("User Not Found"));

        user.updateUser(userReq); //엔티티의 업데이트 전용 메서드 사용
    }
    @Transactional
    public void deleteUser(Long userId){//계정이 삭제되면, 계정의 장바구니에 담긴 cartItem, 장바구니 (Cart), 계정 자체를 모두 순서대로 삭제
        Cart cart = cartRepository.findByUserId(userId); //userId를 fk로 가지는 장바구니 찾기 (해당계정의 장바구니 찾기)
        cartItemRepository.deleteByCartId(cart.getCartId()); // 찾은 cart의 cartId를 fk로 가진 모든 carItem 삭제
        cartRepository.deleteById(cart.getCartId()); //찾은 cart 삭제
        userRepository.deleteById(userId); //마지막으로 해당 User 계정 삭제
    }
}
