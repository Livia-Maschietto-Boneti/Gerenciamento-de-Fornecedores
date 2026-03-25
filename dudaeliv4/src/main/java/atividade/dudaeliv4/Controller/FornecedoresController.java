package atividade.dudaeliv4.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import atividade.dudaeliv4.Model.FornecedoresModel;
import atividade.dudaeliv4.Service.FornecedoresService;

import java.util.List;

@RestController
@RequestMapping("/fornecedores")
public class FornecedoresController {

    @Autowired
    private FornecedoresService fornecedoresService;

    @PostMapping
    public FornecedoresModel criar(@RequestBody FornecedoresModel fornecedor){
        return fornecedoresService.criar(fornecedor);
    }

    @GetMapping
    public List<FornecedoresModel> listar(){
        return fornecedoresService.listar();
    }

    @GetMapping("/{id}")
    public FornecedoresModel buscar(@PathVariable Long id){
        return fornecedoresService.buscar(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        fornecedoresService.deletar(id);
    }
}