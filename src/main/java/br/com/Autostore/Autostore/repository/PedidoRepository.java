package br.com.Autostore.Autostore.repository;

import br.com.Autostore.Autostore.model.Pedido;
import br.com.Autostore.Autostore.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    List<Pedido> findByUsuario(Usuario usuario);

    @Query("SELECT p FROM Pedido p WHERE p.usuario = :usuario AND SIZE(p.itens) > 0")
    Optional<Pedido> findByUsuarioAndItensIsNotEmpty(@Param("usuario") Usuario usuario);

    Optional<Pedido> findByUsuarioAndFinalizadoFalse(Usuario usuario);
}
