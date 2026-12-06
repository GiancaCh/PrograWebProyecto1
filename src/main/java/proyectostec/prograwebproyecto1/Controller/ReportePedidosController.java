package proyectostec.prograwebproyecto1.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import proyectostec.prograwebproyecto1.data.StoreOrder;
import proyectostec.prograwebproyecto1.service.StoreOrderService;

@Controller
@RequestMapping("/admin")
public class ReportePedidosController {

    private final StoreOrderService storeOrderService;

    public ReportePedidosController(StoreOrderService storeOrderService) {
        this.storeOrderService = storeOrderService;
    }

    // Muestra la página con los pedidos de todos los usuarios
    @GetMapping("/reporte_pedidos")
    public String vistaTotalDePedidos(Model model) {
        model.addAttribute("pedidos", storeOrderService.getTodosLosPedidos());
        return "reportegeneralpedidos";
    }

    // Recibe el nuevo estado para cambiarlo
    @PostMapping("/cambiar_estado")
    public String cambiarEstado(@RequestParam("orderId") Long orderId,
                                @RequestParam("estado") StoreOrder.Status estado) {
        storeOrderService.cambiarEstado(orderId, estado);
        return "redirect:/admin/reporte_pedidos";
    }
}
