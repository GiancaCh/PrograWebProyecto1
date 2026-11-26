package proyectostec.prograwebproyecto1.repository;

import org.springframework.data.repository.CrudRepository;
import proyectostec.prograwebproyecto1.data.StoreOrder;

import java.util.List;

public interface StoreOrderRepository extends CrudRepository<StoreOrder, Long> {
    List<StoreOrder> findByUserId(Long userId);
    List<StoreOrder> findByProductId(Long productId);
}
