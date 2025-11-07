package br.com.Autostore.Autostore.Controller;

import br.com.Autostore.Autostore.repository.ProdutoRepository;
import ch.qos.logback.core.model.Model;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ProdutoRepository produtoRepository;

    public HomeController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @GetMapping("/home")
    public String home(Model model) {
        model.addAttribute("produtos", produtoRepository.findAll());
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated()) {
            String username = auth.getName();
            model.addAttribute("nomeUsuario", username);
        }
        return "index";
    }
}
