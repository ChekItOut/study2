package pard.server.com.study2.product;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductRes {
    private Long productId;
    private String productName;
    private Long productPrice;
}
