package pard.server.com.study2.cartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    void deleteByCartId(Long cartId); //유저 서비스에서 호출. 유저가 삭제됐을때 해당 유저의 장바구니를 fk로 가진 모든 cartItem삭제
    void deleteByProductId(Long productId); //product 서비스에서 호출. 상품이 삭제됐을때 해당 상품을 fk로 가진 모든 cartItem삭제
    CartItem findByProductIdAndCartId(Long produtId, Long cartId);
    List<CartItem> findAllByCartId(Long cartId);
    void deleteByProductIdAndCartId(Long userId, Long cartId);
}
