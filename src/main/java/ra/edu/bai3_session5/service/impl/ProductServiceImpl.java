package ra.edu.bai3_session5.service.impl;

import ra.edu.bai3_session5.model.dto.ProductDTO;
import ra.edu.bai3_session5.model.entity.Product;
import ra.edu.bai3_session5.repository.ProductRepository;
import ra.edu.bai3_session5.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public Product createProduct(ProductDTO productDTO) {
        Product product = Product.builder()
                .name(productDTO.getName())
                .price(productDTO.getPrice())
                .build();
        return productRepository.save(product);
    }
    @Override
    public Optional<Product> updateProduct(Long id, ProductDTO productDTO) {
        return productRepository.findById(id).map(existingProduct -> {
            // PUT yêu cầu ghi đè toàn bộ thông tin
            existingProduct.setName(productDTO.getName());
            existingProduct.setPrice(productDTO.getPrice());
            return productRepository.save(existingProduct);
        });
    }

    @Override
    public Optional<Product> patchProduct(Long id, ProductDTO productDTO) {
        return productRepository.findById(id).map(existingProduct -> {
            // PATCH chỉ cập nhật những trường được gửi lên (khác null hoặc hợp lệ)
            if (productDTO.getName() != null && !productDTO.getName().trim().isEmpty()) {
                existingProduct.setName(productDTO.getName());
            }
            if (productDTO.getPrice() > 0) {
                existingProduct.setPrice(productDTO.getPrice());
            }
            return productRepository.save(existingProduct);
        });
    }

    @Override
    public boolean deleteProduct(Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return true; // Xóa thành công
        }
        return false; // Không tìm thấy ID để xóa
    }
}
