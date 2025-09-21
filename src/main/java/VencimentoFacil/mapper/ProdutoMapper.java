package VencimentoFacil.mapper;

import VencimentoFacil.DTO.ProdutoDTO;
import VencimentoFacil.DTO.ProdutoResposeDTO;
import VencimentoFacil.entity.Produto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProdutoMapper {

    @Mapping(target = "categoria", ignore = true) // categoria será setada manualmente
    @Mapping(target = "usuario", ignore = true)
    Produto toEntity(ProdutoDTO produtoDTO);

    @Mapping(source = "categoria.nome", target = "categoriaNome")
    @Mapping(source = "usuario.nome", target = "usuarioNome")
    ProdutoResposeDTO toResponseDTO(Produto produto);
}
