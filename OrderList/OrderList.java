package pard.server.com.study2.OrderList;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderList {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "OrderListId")
    private Long OrderListId; //유저 1명당 1개의 주문내역관리

    @Column(name = "userId")
    private Long userId; //주문목록 주인
}
