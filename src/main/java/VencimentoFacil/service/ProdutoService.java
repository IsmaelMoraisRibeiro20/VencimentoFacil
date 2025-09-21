package VencimentoFacil.service;

import VencimentoFacil.DTO.ProdutoDTO;
import VencimentoFacil.DTO.ProdutoResposeDTO;
import VencimentoFacil.entity.Categoria;
import VencimentoFacil.entity.Produto;
import VencimentoFacil.entity.Usuario;
import VencimentoFacil.exception.*;
import VencimentoFacil.mapper.ProdutoMapper;
import VencimentoFacil.repository.CategoriaRepository;
import VencimentoFacil.repository.ProdutoRepository;
import VencimentoFacil.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ProdutoMapper produtoMapper;

    public ProdutoResposeDTO salvar(ProdutoDTO produtoDTO){
        if(produtoRepository.existsByNome(produtoDTO.getNome())){
            throw new ProdutoJaCadastrado("Produto já cadastrado");
        }
        Categoria categoria = categoriaRepository.findById(produtoDTO.getCategoriaID())
                .orElseThrow(() -> new CategoriaNaoEncontrada("Categoria não encontrada"));

        Usuario usuario = usuarioRepository.findById(produtoDTO.getUsuarioID())
                .orElseThrow(() -> new UsuarioNaoEncontradoException("Usuario não encontrado"));

        Produto produto = produtoMapper.toEntity(produtoDTO);
        produto.setCategoria(categoria);
        produto.setUsuario(usuario);
        Produto produtoSalvo = produtoRepository.save(produto);

        return produtoMapper.toResponseDTO(produtoSalvo);

    }

    public ProdutoResposeDTO editar(ProdutoDTO produtoDTO, Long id){
        Produto produto = produtoRepository.findById(id).orElseThrow(() -> new ProdutoNaoEncontrado("Produto não encontrado"));

        produto.setNome(produtoDTO.getNome());
        produto.setDescricao(produtoDTO.getDescricao());

        Produto produtoEitado = produtoRepository.save(produto);
        return produtoMapper.toResponseDTO(produtoEitado);

    }

    public List<ProdutoResposeDTO> buscarTodos(){
        List<Produto> produtos = produtoRepository.findAll();
        return produtos.stream().map(produtoMapper::toResponseDTO).toList();
    }

    public ProdutoResposeDTO buscarProduto(Long id){
        Produto produtoEncontrado = produtoRepository.findById(id).orElseThrow(() -> new IdProdutonaoEncontrado("Id Do produto nao encontrado"));
        return produtoMapper.toResponseDTO(produtoEncontrado);
    }

    public void excluir(Long id){
        if(!produtoRepository.existsById(id)){
            throw new IdProdutonaoEncontrado("Id do produto não encontrado");
        }
        produtoRepository.deleteById(id);
    }




}
