package br.com.Autostore.Autostore.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPedido;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    private LocalDateTime dataPedido = LocalDateTime.now();

    private Double total = 0.0;

    private boolean finalizado = false;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<ItemPedido> itens = new ArrayList<>();

    //Um pedido poder vários itens. Essa relação é 1:N(Um pedido para muitos itens)
    //mappedBy indica qie o lado dono da relação está em ItemPedido
    //cascade faz com que salvar, atualizar ou excluir um pedido afeta também, seus itens
    //orphanRemoval remove automaticamente os itens que foram retirados da lista
    //fetch faz com que os itens sejam carregados juntos com o pedido.




}
