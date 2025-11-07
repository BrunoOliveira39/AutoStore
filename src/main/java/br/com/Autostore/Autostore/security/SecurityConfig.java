package br.com.Autostore.Autostore.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        // Permite acesso público à tela de login e cadastro
                        .requestMatchers("/", "/login", "/cadastro").permitAll()
                        // Permite acesso público a arquivos estáticos (CSS, JS, Imagens)
                        .requestMatchers("/css/**", "/js/**", "/images/**").permitAll()

                        // --- Regras de ADMIN ---
                        // Ex: Páginas de gerenciamento de produtos (CRUD de produtos)
                        // Qualquer URL que comece com /admin/ só pode ser acessada por ADMIN
                        .requestMatchers("/admin/**").hasRole("ADMIN")

                        // --- Regras de USER ---
                        // Ex: Carrinho, Meus Pedidos (qualquer usuário logado pode acessar)
                        .requestMatchers("/carrinho", "/meus-pedidos").hasRole("USER")

                        // Todo o resto precisa estar autenticado
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        // Define a URL da página de login personalizada (que criaremos com Thymeleaf)
                        .loginPage("/login")
                        // A URL para onde o formulário de login envia os dados (o Spring cuida disso)
                        .loginProcessingUrl("/perform_login")
                        .usernameParameter("email")
                        // Para onde redirecionar após o login bem-sucedido
                        .defaultSuccessUrl("/", true)
                        // Para onde redirecionar se o login falhar
                        .failureUrl("/login?error=true")
                        .permitAll()
                )
                .logout(logout -> logout
                        // URL para acionar o logout
                        .logoutUrl("/logout")
                        // Para onde redirecionar após o logout
                        .logoutSuccessUrl("/login?logout=true")
                        .permitAll()
                );

        return http.build();
    }

    // Bean necessário para o Spring Security gerenciar a autenticação
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }
}



