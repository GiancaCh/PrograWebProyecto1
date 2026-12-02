package proyectostec.prograwebproyecto1.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import proyectostec.prograwebproyecto1.service.ProductService;

@Controller
public class MenuProductController {

    private final ProductService productService;

    public MenuProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/menu_productos")
    public String MenuDeProductos(Model model) {
        model.addAttribute("products", productService.getAllProduct());
        return "menuproductos";
    }

    @GetMapping("/realizar_pedidos")
    public String creacionPedidos(Model model) {
        model.addAttribute("products", productService.getAllProduct());
        return "crearpedidos";
    }

}
