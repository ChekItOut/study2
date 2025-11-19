package pard.server.com.study2.orderListItem;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class OrderListItemRes {
    String productName;
    Long quantity;
}
