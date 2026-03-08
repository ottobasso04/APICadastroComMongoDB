package org.example.services;

import org.example.models.Fornecedor;
import org.example.repositories.FornecedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FornecedorService {

    @Autowired
    private FornecedorRepository fornecedorRepository;

    public Fornecedor save(Fornecedor fornecedor){return fornecedorRepository.save(fornecedor);}

    public List<Fornecedor> findAll(){return fornecedorRepository.findAll();}

}
