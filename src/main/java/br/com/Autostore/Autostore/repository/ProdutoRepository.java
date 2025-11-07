package br.com.Autostore.Autostore.repository;

import br.com.Autostore.Autostore.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
