package proyectostec.prograwebproyecto1.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import proyectostec.prograwebproyecto1.service.UserService;

@Controller
public class PaginaRegistroController {

    private final UserService userService;

    public PaginaRegistroController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String mostrarRegistroUser() {
        return "paginaregistro";
    }

    @PostMapping("register")
    public String procesarRegistro(
            @RequestParam("userFullName") String userFullName,
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            Model model) {
        try {
            userService.registrarUsuario(userFullName, username, password);
            return "redirect:/?registro=true";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
                return "paginaregistro";
        }
    }
}
