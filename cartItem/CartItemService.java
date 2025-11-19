package pard.server.com.study2.cartItem;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pard.server.com.study2.cart.Cart;
import pard.server.com.study2.cart.CartRepository;
import pard.server.com.study2.product.Product;
import pard.server.com.study2.product.ProductRepository;
import pard.server.com.study2.user.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartItemService {
    private final CartItemRepository cartItemRepository;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @Transactional
    public String addCartItem(CartItemReq.CartItemReq1 cartItemReq1) { //장바구니에 상품 추가
        Long requestedUserId = cartItemReq1.getUserId();//우선적으로 dto로 입력받은 userID가 유효한지 확인
        userRepository.findById(requestedUserId)
                .orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다. (ID: " + requestedUserId + ")"));

        Long requestedProductId = cartItemReq1.getProductId(); //dto로 입력받은 productID가 유효한지 확인
        productRepository.findById(requestedProductId)
                .orElseThrow(() -> new RuntimeException("상품을 찾을 수 없습니다. (ID: " + requestedProductId + ")"));

        //입력받은 userId와 productId가 유효한지 확인했으니 이제 장바구니에 넣어야한다.
        Cart cart = cartRepository.findByUserId(cartItemReq1.getUserId()); //해당 계정의 장바구니에 넣기 위해 해당계정의 장바구니를 찾음

        //같은상품이 이미 장바구니에 있는지 확인
        CartItem cartItemForCheck = cartItemRepository.findByProductIdAndCartId(cartItemReq1.getProductId(), cart.getCartId());
        if (cartItemForCheck == null) {//장바구니에 없으면
            CartItem cartItem = CartItem.builder()
                    .cartId(cart.getCartId())
                    .productId(cartItemReq1.getProductId())
                    .quantity(cartItemReq1.getQuantity())
                    .build();
            cartItemRepository.save(cartItem); //레포에 저장
            return "새로운 상품이 장바구니에 저장됐습니다.";
        }else{ //장바구니에 있으면? 기존 수량 + dto에서 추가한 수량으로 수량값 업뎃
            cartItemForCheck.updateQuantity(cartItemForCheck.getQuantity() + cartItemReq1.getQuantity());
            return "똑같은 상품이 장바구니에 이미 있어서 입력한만큼 수량을 증가시켰습니다.";
        }
    }

    public List<CartItemRes> getCartItemList(Long userId) { //해당 게정의 장바구니에 담긴 상품 목록 출력
        //우선적으로 입력받은 userID가 유효한지 확인
        userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다. (ID: " + userId + ")"));

        Cart cart = cartRepository.findByUserId(userId); //유저ID를 fk로 가진 장바구니, 즉 해당 유저의 장바구니 찾기
        List<CartItem> cartItems = cartItemRepository.findAllByCartId(cart.getCartId()); //찾은 장바구니에 있는 item들을 Entitiy형태로 리스트에 저장

        return cartItems.stream().map(cartItem -> {// 장바구니에 있는 Entitiy형태의 item들을 dto형태로 변환
            Product product = productRepository.findById(cartItem.getProductId()) //DTO의 productName 필드를 채우기 위해 productID로 해당 product 찾음
                    .orElseThrow(() -> new RuntimeException("해당 상품을 찾을 수 없습니다."));

            CartItemRes cartItemRes = new CartItemRes(); //변환된 dto 생성
            cartItemRes.setProductName(product.getProductName()); //dto에 위에서 찾은 product의 이름 넣음
            cartItemRes.setQuantity(cartItem.getQuantity()); // quantity넣음
            return cartItemRes; //dto리턴
        }).toList(); //리턴한 dto들을 리스트로 묶어서 리턴
    }

    @Transactional
    public String updateCartItem(CartItemReq.CartItemReq1 cartItemReq1) { //장바구니에 담긴 해당 상품 수량 업뎃
        Long requestedUserId = cartItemReq1.getUserId();//우선적으로 dto로 입력받은 userID가 유효한지 확인
        userRepository.findById(requestedUserId)
                .orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다. (ID: " + requestedUserId + ")"));

        Long requestedProductId = cartItemReq1.getProductId(); //dto로 입력받은 priductID가 유효한지 확인
        productRepository.findById(requestedProductId)
                .orElseThrow(() -> new RuntimeException("상품을 찾을 수 없습니다. (ID: " + requestedProductId + ")"));

        //입력받은 userId와 productId가 유효한지 확인했으니 이제 장바구니에 넣어야한다.
        Cart cart = cartRepository.findByUserId(cartItemReq1.getUserId()); //해당 계정의 장바구니에 넣기 위해 해당계정의 장바구니를 찾음

        CartItem cartItemForCheck = cartItemRepository.findByProductIdAndCartId(cartItemReq1.getProductId(), cart.getCartId()); //같은상품이 이미 장바구니에 있는지 확인
        if (cartItemForCheck == null) {//장바구니에 없으면
            return "장바구니에 해당 상품이 없습니다..";
        }else{ //장바구니에 있으면?
            cartItemForCheck.updateQuantity(cartItemReq1.getQuantity());//dto에서 입력한 수량으로 업데이트
            return "상품의 수량 변경이 완료되었습니다..";
        }
    }

    @Transactional
    public String deleteCartItem(CartItemReq.CartItemReq2 cartItemReq2) { //어떤 계정의 장바구니에서 어떤 상품을 삭제할건지
        Long requestedUserId = cartItemReq2.getUserId();//우선적으로 dto로 입력받은 userID가 유효한지 확인
        userRepository.findById(requestedUserId)
                .orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다. (ID: " + requestedUserId + ")"));

        Long requestedProductId = cartItemReq2.getProductId(); //dto로 입력받은 priductID가 유효한지 확인
        productRepository.findById(requestedProductId)
                .orElseThrow(() -> new RuntimeException("상품을 찾을 수 없습니다. (ID: " + requestedProductId + ")"));

        //입력받은 userId와 productId가 유효한지 확인했으니 이제 해당 유저의 장바구니를 찾는다.
        Cart cart = cartRepository.findByUserId(cartItemReq2.getUserId());

        //해당 계정 장바구니에 담긴 해당 product를 삭제한다.
        // fk로 해당 productId와 cartId를 동시에 가지는 cartItem을 삭제
        cartItemRepository.deleteByProductIdAndCartId(cartItemReq2.getProductId(), cart.getCartId()); //삭제

        return "삭제완료";
    }
}
