package pard.server.com.study2.cart;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cartId")
    private Long cartId; //유저 1명당 1개의 장바구니

    @Column(name = "userId")
    private Long userId; //장바구니의 주인
}
