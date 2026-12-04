package proyectostec.prograwebproyecto1.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class ReportePedidosController {

    @GetMapping("/reporte_pedidos")
    public String VistaTotalDePedidos() {
        return "reportegeneralpedidos";
    }
}
