package proyectostec.prograwebproyecto1.Controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import proyectostec.prograwebproyecto1.data.User;

@Controller
public class PedidosRealizadosController {

    @GetMapping("/pedidos_realizados")
    public String PedidosCreados() {
        return "pedidosrealizados";
    }
}
