package VencimentoFacil.service;

import VencimentoFacil.DTO.CategoriaDTO;
import VencimentoFacil.DTO.CategoriaResponseDTO;
import VencimentoFacil.entity.Categoria;
import VencimentoFacil.exception.CategoriaJacadastrada;
import VencimentoFacil.exception.CategoriaNaoEncontrada;
import VencimentoFacil.exception.IdCategoriaNaoEncontrado;
import VencimentoFacil.mapper.CategoriaMapper;
import VencimentoFacil.repository.CategoriaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {
    @Autowired
    private CategoriaMapper categoriaMapper;

    @Autowired
    private CategoriaRepository categoriaRepository;


    @Transactional
    public CategoriaResponseDTO salvar(CategoriaDTO categoriaDTO){
        if(categoriaRepository.existsByNome(categoriaDTO.getNome())){
            throw new CategoriaJacadastrada("Categoria ja cadastrada");
        }

        Categoria categoria = categoriaMapper.toCategoria(categoriaDTO);
        Categoria categoriaSalva = categoriaRepository.save(categoria);

        return categoriaMapper.toResponseDTO(categoriaSalva);

    }

    @Transactional
    public CategoriaResponseDTO editar(CategoriaDTO categoriaDTO, Long id){
        Categoria categoria = categoriaRepository.findById(id).orElseThrow(() -> new CategoriaNaoEncontrada("Categoria não encontrada"));

        categoria.setNome(categoriaDTO.getNome());
        Categoria categoriaEditado = categoriaRepository.save(categoria);

        return categoriaMapper.toResponseDTO(categoriaEditado);

    }

    @Transactional
    public List<CategoriaResponseDTO> buscarTodos(){
        List<Categoria> categorias = categoriaRepository.findAll();
        return categorias.stream().map(categoriaMapper::toResponseDTO).toList();
    }

    @Transactional
    public CategoriaResponseDTO buscarCategoria(Long id){
        Categoria categoria = categoriaRepository.findById(id).orElseThrow(() -> new IdCategoriaNaoEncontrado("Id não encontrado"));

        return categoriaMapper.toResponseDTO(categoria);
    }

    @Transactional
    public void deletar(Long id){
        Categoria categoria = categoriaRepository.findById(id).orElseThrow(() -> new IdCategoriaNaoEncontrado("Id não encontrado"));
        categoriaRepository.deleteById(id);

    }
}
