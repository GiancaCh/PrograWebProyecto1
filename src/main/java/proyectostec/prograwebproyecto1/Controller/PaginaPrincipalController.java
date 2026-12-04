package proyectostec.prograwebproyecto1.Controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import proyectostec.prograwebproyecto1.data.User;

@Controller
public class PaginaPrincipalController {

    @GetMapping("/inicio")
    public String PaginaPrincipal(@AuthenticationPrincipal User user, Model model) {
        model.addAttribute("user", user);
        return "paginaprincipal";
    }
}
