package ra.edu.bai3_session5.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.edu.bai3_session5.model.entity.Product;
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
