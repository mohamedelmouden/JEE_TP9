package elmouden.security.security_demo.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeDesControlleur {

    @GetMapping("/")
    public String home() {
        return "c'est accessible après faire la connexion.";
    }

    @GetMapping("/user/dashboard")
    public String utilisateurDashboard() {
        return "User space - par USER et aussi ADMIN.";
    }

    @GetMapping("/admin/dashboard")
    public String LadminDashboard() {
        return "Espace admin - just pour le role ADMIN.";
    }
}