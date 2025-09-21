package VencimentoFacil.controller;

import VencimentoFacil.DTO.ProdutoDTO;
import VencimentoFacil.DTO.ProdutoResposeDTO;
import VencimentoFacil.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@Controller
@RequestMapping("/produto")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<ProdutoResposeDTO> salvar(@Valid @RequestBody ProdutoDTO produtoDTO){
        ProdutoResposeDTO produto = produtoService.salvar(produtoDTO);
        URI uri = URI.create("/produtos/" + produto.getId());

        return ResponseEntity.created(uri).body(produto);
    }

    @PutMapping("{id}")
    public ResponseEntity<ProdutoResposeDTO> editar(@Valid @RequestBody ProdutoDTO produtoDTO, @PathVariable Long id){
        return ResponseEntity.ok(produtoService.editar(produtoDTO,id));
    }

    @GetMapping
    public ResponseEntity<List<ProdutoResposeDTO>> buscarTodos(){
        return ResponseEntity.ok(produtoService.buscarTodos());
    }

    @GetMapping("{id}")
    public ResponseEntity<ProdutoResposeDTO> buscarProduto(@PathVariable Long id){
        return  ResponseEntity.ok(produtoService.buscarProduto(id));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id){
        produtoService.excluir(id);
        return ResponseEntity.noContent().build();
    }

}
