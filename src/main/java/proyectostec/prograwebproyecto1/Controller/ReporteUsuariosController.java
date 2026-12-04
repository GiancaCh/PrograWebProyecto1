package proyectostec.prograwebproyecto1.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import proyectostec.prograwebproyecto1.service.UserService;

@Controller
@RequestMapping("/admin")
public class ReporteUsuariosController {

    UserService userService;

    public ReporteUsuariosController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/reporteusuarios")
        public String MostrarReporteUsers(Model model) {
            model.addAttribute("users", userService.getAllUser());
            return "reporteusuarios";
        }
}
