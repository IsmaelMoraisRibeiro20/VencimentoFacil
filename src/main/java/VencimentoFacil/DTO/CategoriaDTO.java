package VencimentoFacil.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoriaDTO {
    @NotBlank(message = "Nome obrigatorio")
    private String nome;

    private Long idProduto;
}
