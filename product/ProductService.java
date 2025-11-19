package pard.server.com.study2.product;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pard.server.com.study2.cartItem.CartItemRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;

    public void createProduct(ProductReq productReq) {//상품 생성
        Product product = Product.builder()
                .productName(productReq.getProductName())
                .productPrice(productReq.getProductPrice())
                .build();
        productRepository.save(product); //저장
    }

    public List<ProductRes> findAll() { //모든 상품을 리스트로 출력
        List<ProductRes> productResList = new ArrayList<>();
        productRepository.findAll().forEach(product -> {
            ProductRes productRes = ProductRes.builder()
                    .productId(product.getProductId())
                    .productName(product.getProductName())
                    .productPrice(product.getProductPrice())
                    .build();
            productResList.add(productRes);
        });
        return productResList;
    }

    @Transactional
    public void productUpdate(Long productId, ProductReq productReq) { //수정할 상품 조회 후, 수정 및 저장
        Product product = productRepository.findById(productId). //수정할 상품 Id로 찾아서
                orElseThrow(() -> new RuntimeException("Product not found"));

        product.productUpdate(productReq); //product 엔티티 자체 수정 메소드 호출 후 저장.
    }

    @Transactional //상품이 삭제되면, 장바구니에 담긴 모든 상품도 삭제되어야한다.
    public void productDelete(Long productId) { //삭제할 상품의 Id를 받는다
        cartItemRepository.deleteByProductId(productId); //해당 상품의 id를 fk로 가지는 cartItem모두 삭제
        productRepository.deleteById(productId); // 상품 자체 삭제
    }
}
