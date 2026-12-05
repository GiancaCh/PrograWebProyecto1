package proyectostec.prograwebproyecto1.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import proyectostec.prograwebproyecto1.data.User;
import proyectostec.prograwebproyecto1.repository.UserRepository;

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

    public Iterable<User> getAllUsers(){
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

    public Optional<User> getUserById(Long id) {
        if (id == null || id < 0) {
            return Optional.empty();
        }
        return userRepository.findById(id);
    }

    public Optional<User> getUserByUsername(String username){
        if (username == null || username.trim().isEmpty()) {
            return Optional.empty();
        }
        return userRepository.findByUsername(username);
    }

    public void deleteUserById(Long Id) {
        userRepository.deleteById(Id);
    }

    public User createUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public User UpdateUser(Long id, User updatedUser) {
        return userRepository.findById(id)
                .map(existingUser -> {
                    if (updatedUser.getUserFullName() != null && !updatedUser.getUserFullName().trim().isEmpty()) {
                        existingUser.setUserFullName(updatedUser.getUserFullName().trim());
                    }
                    if (updatedUser.getUsername() != null && !updatedUser.getUsername().trim().isEmpty()) {
                        existingUser.setUsername(updatedUser.getUsername().trim());
                    }
                    if (updatedUser.getEmail() != null && !updatedUser.getEmail().trim().isEmpty()) {
                        existingUser.setEmail(updatedUser.getEmail().trim());
                    }
                    if (updatedUser.getPassword() != null && !updatedUser.getPassword().trim().isEmpty()) {
                        existingUser.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
                    }
                    if (updatedUser.getUserType() != null) {
                        existingUser.setUserType(updatedUser.getUserType());
                    }
                    return userRepository.save(existingUser);
                })
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID:" + id));
    }

    public void updateToAdmin(Long id) {
        User updateUser = userRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con ID:" + id));
        updateUser.setUserType(User.Type.ADMIN);
        userRepository.save(updateUser);
    }
}
