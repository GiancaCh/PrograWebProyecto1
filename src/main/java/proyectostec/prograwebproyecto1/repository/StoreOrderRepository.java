package proyectostec.prograwebproyecto1.repository;

import org.springframework.data.repository.CrudRepository;
import proyectostec.prograwebproyecto1.data.StoreOrder;

import java.util.Optional;

public interface StoreOrderRepository extends CrudRepository<StoreOrder, Long> {
    Optional<StoreOrder> findByOrderId(Long orderId);
    Optional<StoreOrder> findByUserId(Long UserId);
    Optional<StoreOrder> findByProductId(Long productId);
}
