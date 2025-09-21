package VencimentoFacil.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Lote {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "produto_id")
    private Produto produto;
}
