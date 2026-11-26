package proyectostec.prograwebproyecto1.repository;

import org.springframework.data.repository.CrudRepository;
import proyectostec.prograwebproyecto1.data.User;

import java.util.Optional;

public interface UserRepository extends CrudRepository<User, Long> {
    Optional<User> findByUserId(Long userId);
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
}
