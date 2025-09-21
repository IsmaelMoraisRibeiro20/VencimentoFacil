package VencimentoFacil.mapper;

import VencimentoFacil.DTO.UsuarioDTO;
import VencimentoFacil.DTO.UsuarioDtoResponse;
import VencimentoFacil.entity.Usuario;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring") // Spring vai gerenciar o bean
public interface UsuarioMapper {

    // DTO → Entity
    Usuario toEntity(UsuarioDTO dto);

    // Entity → DTO
    UsuarioDtoResponse toResponseDTO(Usuario usuario);
}
