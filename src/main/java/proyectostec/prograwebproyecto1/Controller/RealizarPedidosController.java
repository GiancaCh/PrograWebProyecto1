package proyectostec.prograwebproyecto1.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import proyectostec.prograwebproyecto1.service.ProductService;

@Controller
public class RealizarPedidosController {

    private ProductService productService;

    public RealizarPedidosController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/realizar_pedidos")
    public String creacionPedidos(Model model) {
        model.addAttribute("products", productService.getAllProduct());
        return "crearpedidos";
    }
}
