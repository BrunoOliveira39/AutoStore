package br.com.Autostore.Autostore.config;

import br.com.Autostore.Autostore.model.Usuario;
import br.com.Autostore.Autostore.model.UserRole;
import br.com.Autostore.Autostore.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeedingConfig {

    // 1. Disponibiliza o BCrypt para toda a aplicação (necessário para o Spring Security)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // 2. Este é o código que roda na inicialização
    @Bean
    CommandLineRunner run(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Verificamos se o admin já existe no banco
            if (usuarioRepository.findByEmail("admin@autostore.com").isEmpty()) {

                // ----> DEFINE A SENHA DO ADMIN <----
                String senhaAdmin = "admin123";

                // Criptografamos a senha
                String senhaCriptografada = passwordEncoder.encode(senhaAdmin);

                // Criamos o novo usuário ADMIN
                Usuario admin = new Usuario(
                        null,
                        "Administrador",
                        "admin@autostore.com", // O login dele
                        senhaCriptografada,   // A senha JÁ CRIPTOGRAFADA
                        UserRole.ADMIN
                );

                // Salvamos o admin no banco
                usuarioRepository.save(admin);
                System.out.println(">>> Usuário ADMIN padrão criado com sucesso!");
            }
        };
    }
}
