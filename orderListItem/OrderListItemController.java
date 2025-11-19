package pard.server.com.study2.orderListItem;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import pard.server.com.study2.cartItem.CartItemService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orderListItem")
public class OrderListItemController {
    private final OrderListItemService orderListItemService;

    @PostMapping("/{userId}") //구매확정! 해당계정의 장바구니에 있는 모든 상품을 구매목록으로 옮기고 장바구니 비우기
    public String purchase(@PathVariable Long userId) {
        return orderListItemService.purchase(userId);
    }

    @GetMapping("/{userId}") //해당 계정의 구매목록 확인
    public List<OrderListItemRes> getOrderListItem(@PathVariable Long userId) {
        return orderListItemService.getOrderList(userId);

    }
}
