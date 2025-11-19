package pard.server.com.study2.cartItem;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cartItemId")
    private Long cartItemId;

    @Column(name = "cartId")
    private Long cartId; //어느 장바구니에 담겼는지 = 어느 유저의 장바구니에 담긴 상품인지

    @Column(name = "produtId") //어느 상품인지
    private Long productId;

    @Column(name = "quantity") //개수는 몇개인지
    private Long quantity;

    public void updateQuantity(Long quantity){ //수량 업뎃 메소드 구현
        this.quantity = quantity;
    }
}
