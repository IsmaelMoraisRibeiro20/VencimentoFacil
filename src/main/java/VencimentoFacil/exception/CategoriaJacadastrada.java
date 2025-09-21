package VencimentoFacil.exception;

import VencimentoFacil.repository.CategoriaRepository;

public class CategoriaJacadastrada extends RuntimeException{
    public CategoriaJacadastrada(String message){
        super(message);
    }

}
