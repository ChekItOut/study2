package pard.server.com.study2.orderListItem;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pard.server.com.study2.OrderList.OrderList;
import pard.server.com.study2.OrderList.OrderListRepository;
import pard.server.com.study2.cart.Cart;
import pard.server.com.study2.cart.CartRepository;
import pard.server.com.study2.cartItem.CartItem;
import pard.server.com.study2.cartItem.CartItemRepository;
import pard.server.com.study2.cartItem.CartItemRes;
import pard.server.com.study2.product.Product;
import pard.server.com.study2.product.ProductRepository;
import pard.server.com.study2.user.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderListItemService {
    private final OrderListItemRepository orderListItemRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final OrderListRepository orderListRepository;

    @Transactional
    public String purchase(Long userId){ //유저의 장바구니에 담긴 모든 품목을 구매내역으로 옮기고, 장바구니 모두 비우기
        Cart cart = cartRepository.findByUserId(userId); //해당 유저의 장바구니를 찾는다.

        cartItemRepository.findAllByCartId(cart.getCartId()).forEach(cartItem -> {
            Product product = productRepository.findById(cartItem.getProductId()) //productName 필드를 채우기 위해 product찾기
                    .orElseThrow(() -> new RuntimeException("상품을 찾을 수 없습니다."));

            OrderListItem item = OrderListItem.builder()
                    .orderListId(userId)
                    .productName(product.getProductName())
                    .quantity(cartItem.getQuantity())
                    .build();
            orderListItemRepository.save(item); //해당상품을 구매목록에 저장
            cartItemRepository.delete(cartItem); //장바구니에서 해당 상품 삭제
        });

        return "구매완료";
    }

    //해당 계정의 구매목록 리턴
    public List<OrderListItemRes> getOrderList(Long userId){
        //우선적으로 입력받은 userID가 유효한지 확인
        orderListItemRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("유저를 찾을 수 없습니다. (ID: " + userId + ")"));

        OrderList orderList = orderListRepository.findByUserId(userId); //userId를 fk로 가진 orderlist찾기 (해당계쩡의 구매목록 찾기)
        List<OrderListItem> orderListItem = orderListItemRepository.findAllByOrderListId(orderList.getOrderListId()); //해당계정 구매목록에 있는 item들을 Entitiy형태로 리스트에 저장

        return orderListItem.stream().map(orderListItems -> {// Entitiy형태의 item들을 dto형태로 변환
            OrderListItemRes orderListItemRes = new OrderListItemRes(); //변환된 dto 생성
            orderListItemRes.setProductName(orderListItems.getProductName()); //dto에 product의 이름 넣음
            orderListItemRes.setQuantity(orderListItems.getQuantity()); // quantity넣음
            return orderListItemRes; //dto리턴
        }).toList(); //리턴한 dto들을 리스트로 묶어서 리턴
    }
}
