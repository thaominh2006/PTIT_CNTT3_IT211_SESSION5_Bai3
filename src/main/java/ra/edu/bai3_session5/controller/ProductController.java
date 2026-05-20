package ra.edu.bai3_session5.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;


import java.util.List;
@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    /**
     * 1. LẤY DANH SÁCH SẢN PHẨM (GET)
     * URL: GET http://localhost:8080/api/products
     */
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return new ResponseEntity<>(products, HttpStatus.OK); // 200 OK
    }

    /**
     * 2. LẤY CHI TIẾT SẢN PHẨM (GET THEO ID)
     * URL: GET http://localhost:8080/api/products/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(product -> new ResponseEntity<>(product, HttpStatus.OK)) // 200 OK nếu thấy
                .orElse(ResponseEntity.notFound().build()); // 404 Not Found nếu không thấy
    }

    /**
     * 3. THÊM MỚI SẢN PHẨM (POST)
     * URL: POST http://localhost:8080/api/products
     */
    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody ProductDTO productDTO) {
        Product savedProduct = productService.createProduct(productDTO);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED); // 201 Created
    }

    /**
     * 1 & 2. API PUT: Sửa đổi toàn bộ thông tin sản phẩm
     * Yêu cầu: Client phải gửi đầy đủ name và price, nếu thiếu trả về 400 nhờ @Valid.
     * URL: PUT http://localhost:8080/api/products/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductDTO productDTO) {

        return productService.updateProduct(id, productDTO)
                .map(product -> new ResponseEntity<>(product, HttpStatus.OK)) // 200 OK nếu thành công
                .orElse(ResponseEntity.notFound().build()); // 404 Not Found nếu id không tồn tại
    }

    /**
     * 3. API PATCH: Cập nhật một phần (Vá dữ liệu)
     * Yêu cầu: Không dùng @Valid vì client có thể chỉ gửi lẻ 1 trường name hoặc price.
     * URL: PATCH http://localhost:8080/api/products/{id}
     */
    @PatchMapping("/{id}")
    public ResponseEntity<Product> patchProduct(
            @PathVariable Long id,
            @RequestBody ProductDTO productDTO) {

        return productService.patchProduct(id, productDTO)
                .map(product -> new ResponseEntity<>(product, HttpStatus.OK)) // 200 OK
                .orElse(ResponseEntity.notFound().build()); // 404 Not Found nếu không tồn tại
    }

    /**
     * 4 & 5. API DELETE: Xóa sản phẩm khỏi DB
     * Yêu cầu: Thành công trả về 204 No Content, không thấy trả về 404.
     * URL: DELETE http://localhost:8080/api/products/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        boolean isDeleted = productService.deleteProduct(id);
        if (isDeleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); // 204 No Content
        } else {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }
}
