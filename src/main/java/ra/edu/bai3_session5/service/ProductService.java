package ra.edu.bai3_session5.service;
import ra.edu.bai3_session5.model.dto.ProductDTO;
import ra.edu.bai3_session5.model.entity.Product;

import java.util.List;
import java.util.Optional;
public interface ProductService {
    List<Product> getAllProducts();
    Optional<Product> getProductById(Long id);
    Product createProduct(ProductDTO productDTO);
    Optional<Product> updateProduct(Long id, ProductDTO productDTO);
    Optional<Product> patchProduct(Long id, ProductDTO productDTO);
    boolean deleteProduct(Long id);
}
