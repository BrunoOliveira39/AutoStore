package br.com.Autostore.Autostore.Controller;

import br.com.Autostore.Autostore.dto.CadastroDTO;
import br.com.Autostore.Autostore.model.Usuario;
import br.com.Autostore.Autostore.model.UserRole;
import br.com.Autostore.Autostore.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AutenticacaoController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Retorna a página de login
    @GetMapping("/login")
    public String loginPage() {
        return "login"; // Nome do arquivo: /resources/templates/login.html
    }

    // Retorna a página de cadastro
    @GetMapping("/cadastro")
    public String cadastroPage() {
        return "cadastro"; // Nome do arquivo: /resources/templates/cadastro.html
    }

    // Processa o formulário de cadastro
    @PostMapping("/cadastro")
    public String realizarCadastro(@ModelAttribute CadastroDTO dados) {

        // 1. Verifica se o e-mail já está em uso
        if (usuarioRepository.findByEmail(dados.email()).isPresent()) {
            //_Idealmente, aqui você adicionaria uma mensagem de erro para o usuário
            return "redirect:/cadastro?error=email";
        }

        // 2. Criptografa a senha
        String senhaCriptografada = passwordEncoder.encode(dados.senha());

        // 3. Cria o novo usuário (sempre com a role USER)
        Usuario novoUsuario = new Usuario(
                dados.nome(),
                dados.email(),
                senhaCriptografada,
                UserRole.USER
        );

        // 4. Salva no banco
        usuarioRepository.save(novoUsuario);

        // 5. Redireciona para a tela de login com uma mensagem de sucesso
        return "redirect:/login?success=true";
    }
}
