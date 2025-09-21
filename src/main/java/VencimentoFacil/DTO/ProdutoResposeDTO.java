package VencimentoFacil.DTO;

import lombok.Data;

@Data
public class ProdutoResposeDTO {

    private Long id;
    private String nome;
    private String descricao;
    private String categoriaNome; // <- precisa existir aqui
    private String UsuarioNome;


}
