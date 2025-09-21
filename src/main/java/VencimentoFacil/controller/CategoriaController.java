package VencimentoFacil.controller;

import VencimentoFacil.DTO.CategoriaDTO;
import VencimentoFacil.DTO.CategoriaResponseDTO;
import VencimentoFacil.entity.Categoria;
import VencimentoFacil.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@Controller
@RequestMapping("/categoria")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @PostMapping("")
    public ResponseEntity<CategoriaResponseDTO> salvar(@Valid @RequestBody CategoriaDTO categoriaDTO){
        CategoriaResponseDTO categoria = categoriaService.salvar(categoriaDTO);
        URI uri = URI.create("/categoria/" + categoria.getId());

        return ResponseEntity.created(uri).body(categoria);

    }

    @PutMapping("{id}")
    public ResponseEntity<CategoriaResponseDTO> editar(@Valid @RequestBody CategoriaDTO categoriaDTO, @PathVariable Long id){
        return ResponseEntity.ok(categoriaService.editar(categoriaDTO, id));
    }

    @GetMapping("")
    public ResponseEntity<List<CategoriaResponseDTO>> buscarTodos(){
        return ResponseEntity.ok(categoriaService.buscarTodos());
    }

    @GetMapping("{id}")
    public ResponseEntity<CategoriaResponseDTO> buscarProduto(@PathVariable Long id){
        return ResponseEntity.ok(categoriaService.buscarCategoria(id));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        categoriaService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
