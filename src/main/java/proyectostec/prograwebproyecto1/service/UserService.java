package proyectostec.prograwebproyecto1.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import proyectostec.prograwebproyecto1.data.User;
import proyectostec.prograwebproyecto1.repository.UserRepository;

import java.util.Locale;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Optional<User> authenticate(String username){
        if (username == null || username.trim().isEmpty()) {
            return Optional.empty();
        }
        return userRepository.findByUsername(username);
    }

    public Iterable<User> getAllUser(){
        return userRepository.findAll();
    }

    public User registrarUsuario(String userFullName, String username, String rawPassword) {
        String cleanUsername = username.trim().toLowerCase();

        if (userRepository.findByUsername(cleanUsername).isPresent()) {
            throw new IllegalArgumentException("El nombre de usuario ya existe.");
        }

        User newUser = new User();
        newUser.setUserFullName(userFullName);
        newUser.setUsername(username.trim());
        newUser.setEmail(cleanUsername + "@gmail.com");
        newUser.setPassword(passwordEncoder.encode(rawPassword));
        newUser.setUserType(User.Type.REGULAR);

        return userRepository.save(newUser);
    }

    public void deleteUserById(Long Id) {
        userRepository.deleteById(Id);
    }

    public void updateToAdmin(Long id) {
        User updateUser = userRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con ID:" + id));
        updateUser.setUserType(User.Type.ADMIN);
        userRepository.save(updateUser);
    }
}
