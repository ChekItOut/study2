package pard.server.com.study2.cartItem;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CartItemRes {
    String productName;
    Long quantity;
}
