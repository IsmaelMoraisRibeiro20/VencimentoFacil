package VencimentoFacil.service;

import VencimentoFacil.DTO.UsuarioDTO;
import VencimentoFacil.DTO.UsuarioDtoResponse;
import VencimentoFacil.entity.Usuario;
import VencimentoFacil.exception.EmailJaCadastradoException;
import VencimentoFacil.exception.UsuarioNaoEncontradoException;
import VencimentoFacil.mapper.UsuarioMapper;
import VencimentoFacil.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository userRepository;

    @Autowired
    private UsuarioMapper userMapper;


    public UsuarioDtoResponse salvar(UsuarioDTO userDto){

        if(userRepository.existsByEmail(userDto.getEmail())){
            throw new EmailJaCadastradoException("Email já cadastrado");
        }

        Usuario user = userMapper.toEntity(userDto);
        Usuario userSalvo = userRepository.save(user);

        return userMapper.toResponseDTO(userSalvo);
    }

    public UsuarioDtoResponse editar(UsuarioDTO userDTO, Long id){
        Usuario user = userRepository.findById(id).orElseThrow(() -> new UsuarioNaoEncontradoException("Usuario não encontrado"));


        user.setNome(userDTO.getNome());
        user.setEmail(userDTO.getEmail());
        user.setSenha(userDTO.getSenha());

        Usuario userEditado = userRepository.save(user);
        return userMapper.toResponseDTO(userEditado);


    }

    public UsuarioDtoResponse buscarUsuario(Long id){
        Usuario userBuscado = userRepository.findById(id).orElseThrow(() -> new UsuarioNaoEncontradoException("Usuario não foi encontrado"));
        return userMapper.toResponseDTO(userBuscado);
    }

    public List<UsuarioDtoResponse> buscarTodos(){
        List<Usuario> usuarios = userRepository.findAll();
        return usuarios.stream().map(userMapper::toResponseDTO).toList();

    }

    public void excluir(Long id){
        if(!userRepository.existsById(id)){
            throw new UsuarioNaoEncontradoException("Usuário não encontrado para exclusão");
        }
        userRepository.deleteById(id);
    }



}
