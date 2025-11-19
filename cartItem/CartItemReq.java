package pard.server.com.study2.cartItem;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

public class CartItemReq {
    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    public static class CartItemReq1{
        private Long userId;
        private Long productId;
        private Long quantity;
    }

    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    public static class CartItemReq2{
        private Long userId;
        private Long productId;
    }
}
