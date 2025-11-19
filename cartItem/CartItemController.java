package pard.server.com.study2.cartItem;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cartItem")
public class CartItemController {
    private final CartItemService cartItemService;

    @PostMapping("") //장바구니에 상품추가 (누구의 장바구니(userId)에, 무슨상품(productId)을, 몇개 담을건지 )
    public String addCartItem(@RequestBody CartItemReq.CartItemReq1 cartItemReq1) {
        return cartItemService.addCartItem(cartItemReq1);
    }

    @GetMapping("/{userId}") //해당계정의 장바구니에 담긴 item들 목록 조회
    public List<CartItemRes> getCartItemList(@PathVariable Long userId) {
        return cartItemService.getCartItemList(userId);
    }

    @PatchMapping("") //어떤 계정의 장바구니의 어떤 상품의 개수를 몇으로 바꿀것인지
    public String updateCartItem(@RequestBody CartItemReq.CartItemReq1 cartItemReq1) {
        return cartItemService.updateCartItem(cartItemReq1);
    }

    @DeleteMapping("") //해당 상품 장바구니에서 빼기
    public String deleteCartItem(@RequestBody CartItemReq.CartItemReq2 cartItemReq2) {
        return cartItemService.deleteCartItem(cartItemReq2);
    }
}
