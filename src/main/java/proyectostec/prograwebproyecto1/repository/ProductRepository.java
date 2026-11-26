package proyectostec.prograwebproyecto1.repository;

import org.springframework.data.repository.CrudRepository;
import proyectostec.prograwebproyecto1.data.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends CrudRepository<Product, Long> {
    Optional<Product> findByProductName(String productName);
    List<Product> findByStockQuantity(Integer stockQuantity);
}

