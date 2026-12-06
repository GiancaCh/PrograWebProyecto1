package proyectostec.prograwebproyecto1.Controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import proyectostec.prograwebproyecto1.data.User;
import proyectostec.prograwebproyecto1.service.StoreOrderService;

@Controller
public class PedidosRealizadosController {

    private final StoreOrderService storeOrderService;

    public PedidosRealizadosController(StoreOrderService storeOrderService) {
        this.storeOrderService = storeOrderService;
    }

    @GetMapping("/pedidos_realizados")
    public String pedidosCreados(@AuthenticationPrincipal User user, Model model) {
        model.addAttribute("pedidos", storeOrderService.getPedidosDeUsuario(user.getUserId()));
        return "pedidosrealizados";
    }
}
