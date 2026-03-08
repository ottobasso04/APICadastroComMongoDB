package org.example.controllers;

import org.example.models.Endereco;
import org.example.repositories.EnderecoRepository;
import org.example.services.EnderecoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EnderecoController {

    @Autowired
    private EnderecoService enderecoService;

    @PostMapping("AtividadeAula4/Endereco")
    public Endereco save(Endereco endereco){
        return enderecoService.save(endereco);
    }

    @GetMapping("AtividadeAula4/Endereco")
    public List<Endereco> findAll(){return enderecoService.findAll();}
}
