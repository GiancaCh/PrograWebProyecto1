package proyectostec.prograwebproyecto1.service;

import org.springframework.stereotype.Service;
import proyectostec.prograwebproyecto1.data.Product;
import proyectostec.prograwebproyecto1.data.StoreOrder;
import proyectostec.prograwebproyecto1.data.User;
import proyectostec.prograwebproyecto1.repository.ProductRepository;
import proyectostec.prograwebproyecto1.repository.StoreOrderRepository;
import proyectostec.prograwebproyecto1.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class StoreOrderService {

    private final StoreOrderRepository storeOrderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public StoreOrderService(StoreOrderRepository storeOrderRepository, ProductRepository productRepository, UserRepository userRepository) {
        this.storeOrderRepository = storeOrderRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    // Registra un pedido nuevo, busca el producto, le descuenta la cantidad pedida al stock.
    public void crearPedido(Long userId, Long productId, Integer cantidad) {
        Product producto = productRepository.findById(productId).get();

        producto.setStockQuantity(producto.getStockQuantity() - cantidad);
        productRepository.save(producto);

        StoreOrder pedido = new StoreOrder();
        pedido.setUserId(userId);
        pedido.setProductId(productId);
        pedido.setProductQuantity(cantidad);
        pedido.setOrderDate(LocalDateTime.now());
        pedido.setOrderStatus(StoreOrder.Status.NUEVO);
        storeOrderRepository.save(pedido);
    }

    // Devuelve solo los pedidos de un usuario.
    public List<StoreOrder> getPedidosDeUsuario(Long userId) {
        List<StoreOrder> pedidos = storeOrderRepository.findByUserId(userId);
        for (StoreOrder pedido : pedidos) {
            completarDatos(pedido);
        }
        return pedidos;
    }

    // Devuelve los pedidos de todos los usuarios.
    public List<StoreOrder> getTodosLosPedidos() {
        List<StoreOrder> pedidos = new ArrayList<>();
        for (StoreOrder pedido : storeOrderRepository.findAll()) {
            completarDatos(pedido);
            pedidos.add(pedido);
        }
        return pedidos;
    }

    // Cambia el estado de un pedido.
    public void cambiarEstado(Long orderId, StoreOrder.Status nuevoEstado) {
        StoreOrder pedido = storeOrderRepository.findById(orderId).get();
        pedido.setOrderStatus(nuevoEstado);
        storeOrderRepository.save(pedido);
    }

    // Busca los datos en sus repositorios y se dejan en los campos @Transient (nombre del producto,
    // nombre de usuario y total = precio x cantidad, que al final solo se muestran no se guardan en la base de datos).
    private void completarDatos(StoreOrder pedido) {
        Product producto = productRepository.findById(pedido.getProductId()).orElse(null);
        User usuario = userRepository.findById(pedido.getUserId()).orElse(null);

        pedido.setProductName(producto != null ? producto.getProductName() : "Producto eliminado");
        pedido.setUsername(usuario != null ? usuario.getUsername() : "Usuario eliminado");

        int precio = (producto != null) ? producto.getUnitPrice() : 0;
        pedido.setTotal(precio * pedido.getProductQuantity());
    }
}