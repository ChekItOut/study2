package pard.server.com.study2.OrderList;

import lombok.RequiredArgsConstructor;
import org.hibernate.query.Order;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderListService {
    private final OrderListRepository orderListRepository;

    //userService에 의해 호출된다.
    public void createOrderList(Long userId){ //유저가 생성되면 해당 유저가 가져야할 주문목록 생성
        OrderList orderList = OrderList.builder()
                .userId(userId)
                .build();
        orderListRepository.save(orderList);
    }
}
