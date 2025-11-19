package pard.server.com.study2.product;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/product")
public class ProductController {
    private final ProductService productService;

    @PostMapping("") //상품 등록
    public String createProduct(@RequestBody ProductReq productReq) { //이름과 가격을 담은 DTO
        productService.createProduct(productReq);
        return "상품 등록 완료";
    }

    @GetMapping("findAll") //쇼핑몰에 등록된 모든 상품리스트 출력 (productId, 이름, 가격)
    public List<ProductRes> findAll() {
        return productService.findAll();
    }

    @PatchMapping("/{productId}") //수정할 상품ID와 수정된 정보 RequestBody로 받음
    public String updateProduct(@PathVariable Long productId, @RequestBody ProductReq productReq) {
        productService.productUpdate(productId, productReq);
        return "수정완료";
    }

    @DeleteMapping("/{productId}")
    public String deleteProduct(@PathVariable Long productId) {
        productService.productDelete(productId);
        return "삭제완료";
    }

}
