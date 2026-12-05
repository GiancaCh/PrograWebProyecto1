package proyectostec.prograwebproyecto1.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import proyectostec.prograwebproyecto1.service.UserService;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class ReporteUsuariosController {

    UserService userService;

    public ReporteUsuariosController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/reporteusuarios")
        public String MostrarReporteUsers(Model model) {
            model.addAttribute("users", userService.getAllUsers());
            return "reporteusuarios";
        }

    @PostMapping("/usuarios/eliminar/{id}")
    public String deleteUSer(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            userService.deleteUserById(id);
            redirectAttributes.addFlashAttribute("mensaje", "Usuario eliminado correctamente");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/reporteusuarios";
    }

    @PostMapping("/usuarios/update/{id}")
    public String updateUSer(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            userService.updateToAdmin(id);
            redirectAttributes.addFlashAttribute("mensaje", "Usuario ascendido a Admin correctamente");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/reporteusuarios";
    }
}
