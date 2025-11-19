package pard.server.com.study2.product;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "productId")
    private Long productId;

    @Column(name = "productName")
    private String productName;

    @Column(name = "productPrice")
    private Long productPrice;

    public void productUpdate(ProductReq productReq){
        this.productName = productReq.getProductName();
        this.productPrice = productReq.getProductPrice();
    }
}
