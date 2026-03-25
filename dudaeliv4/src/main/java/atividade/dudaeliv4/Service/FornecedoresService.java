package atividade.dudaeliv4.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import atividade.dudaeliv4.Model.FornecedoresModel;
import atividade.dudaeliv4.Repository.FornecedoresRepository;

import java.util.List;

@Service
public class FornecedoresService {

    @Autowired
    private FornecedoresRepository repository;

    public FornecedoresModel criar(FornecedoresModel fornecedor){
        return repository.save(fornecedor);
    }

    public List<FornecedoresModel> listar(){
        return repository.findAll();
    }

    public FornecedoresModel buscar(Long id){
        return repository.findById(id).orElse(null);
    }

    public void deletar(Long id){
        repository.deleteById(id);
    }
}