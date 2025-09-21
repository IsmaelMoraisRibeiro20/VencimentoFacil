package VencimentoFacil.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProdutoDTO {

    @NotBlank(message = "Nome obrigatorio")
    private String nome;

    private String descricao;

    private Long usuarioID;

    private Long categoriaID;
}
