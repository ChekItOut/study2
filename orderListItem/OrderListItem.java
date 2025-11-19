package pard.server.com.study2.orderListItem;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderListItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "orderListItemId")
    private Long orderListItemId;

    @Column(name = "orderListId")
    private Long orderListId; //어느 주문목록에 있는지 = 어느 유저의 주문목록에 담긴 상품인지

    @Column(name = "productName") //어느 상품인지 이름
    private String productName;

    @Column(name = "quantity") //개수는 몇개인지
    private Long quantity;

}
