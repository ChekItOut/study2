package pard.server.com.study2.cart;
import org.springframework.data.jpa.repository.JpaRepository;
import pard.server.com.study2.cartItem.CartItem;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Cart findByUserId(Long userId);
}
