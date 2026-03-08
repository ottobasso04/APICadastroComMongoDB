package org.example.controllers;

import org.example.models.Fornecedor;
import org.example.services.FornecedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class FornecedorController {

    @Autowired
    private FornecedorService fornecedorService;

    @PostMapping("AtividadeAula4/Fornecedor")
    public Fornecedor save (@RequestBody Fornecedor fornecedor){
        return fornecedorService.save(fornecedor);
    }

    @GetMapping("AtividadeAula4/Fornecedor")
    public List<Fornecedor> findAll(){return fornecedorService.findAll();}
}
