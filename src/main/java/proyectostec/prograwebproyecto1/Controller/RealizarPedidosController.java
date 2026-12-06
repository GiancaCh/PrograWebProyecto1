package proyectostec.prograwebproyecto1.Controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import proyectostec.prograwebproyecto1.data.User;
import proyectostec.prograwebproyecto1.service.ProductService;
import proyectostec.prograwebproyecto1.service.StoreOrderService;

@Controller
public class RealizarPedidosController {

    private final ProductService productService;
    private final StoreOrderService storeOrderService;

    public RealizarPedidosController(ProductService productService, StoreOrderService storeOrderService) {
        this.productService = productService;
        this.storeOrderService = storeOrderService;
    }

    // La lista de productos del labal
    @GetMapping("/realizar_pedidos")
    public String creacionPedidos(Model model) {
        model.addAttribute("products", productService.getAllProduct());
        return "crearpedidos";
    }

    // Muestra la página con los pedidos de todos los usuarios
    @PostMapping("/realizar_pedidos")
    public String crearPedido(@RequestParam("productId") Long productId,
                              @RequestParam("cantidad") Integer cantidad,
                              @AuthenticationPrincipal User user) {
        storeOrderService.crearPedido(user.getUserId(), productId, cantidad);
        return "redirect:/pedidos_realizados";
    }
}
