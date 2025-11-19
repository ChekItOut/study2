package pard.server.com.study2.orderListItem;
import org.springframework.data.jpa.repository.JpaRepository;
import pard.server.com.study2.cartItem.CartItem;

import java.util.List;
public interface OrderListItemRepository extends JpaRepository<OrderListItem, Long> {
    List<OrderListItem> findAllByOrderListId(Long cartId);
}
