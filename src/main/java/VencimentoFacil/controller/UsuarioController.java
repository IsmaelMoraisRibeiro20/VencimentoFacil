package VencimentoFacil.controller;

import VencimentoFacil.DTO.UsuarioDTO;
import VencimentoFacil.DTO.UsuarioDtoResponse;
import VencimentoFacil.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService userService;

    @PostMapping
    public ResponseEntity<UsuarioDtoResponse> salvar (@Valid @RequestBody UsuarioDTO userDTO){
        UsuarioDtoResponse usuario = userService.salvar(userDTO);

        // Retorna 201 Created e adiciona no header a URI do recurso
        URI uri = URI.create("/usuarios/" + usuario.getId());

        return ResponseEntity.created(uri).body(usuario);
    }

    @PutMapping("{id}")
    public ResponseEntity<UsuarioDtoResponse> editar(@Valid @RequestBody UsuarioDTO userDTO,@PathVariable Long id){
        UsuarioDtoResponse usuarioEditado = userService.editar(userDTO, id);
        return ResponseEntity.ok(usuarioEditado);
    }

    @GetMapping
    public ResponseEntity<List<UsuarioDtoResponse>> listarTodos(){
        List<UsuarioDtoResponse> listUsers = userService.buscarTodos();
        return ResponseEntity.ok(listUsers);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDtoResponse> buscarUsuario(@PathVariable Long id){
        return  ResponseEntity.ok(userService.buscarUsuario(id));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id){
       userService.excluir(id);
       return ResponseEntity.noContent().build();
    }





}
