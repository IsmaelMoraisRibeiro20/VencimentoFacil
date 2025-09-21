package VencimentoFacil.mapper;

import VencimentoFacil.DTO.CategoriaDTO;
import VencimentoFacil.DTO.CategoriaResponseDTO;
import VencimentoFacil.entity.Categoria;
import jakarta.validation.constraints.NotBlank;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {

    Categoria toCategoria(CategoriaDTO categoriaDTO);
    CategoriaResponseDTO toResponseDTO(Categoria categoria);


}
