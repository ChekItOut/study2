package pard.server.com.study2.OrderList;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderListRepository extends JpaRepository<OrderList, Long> {
    OrderList findByUserId(Long userId);
}
