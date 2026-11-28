package com.example.unisal.thalia.api_concessionaria.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.example.unisal.thalia.api_concessionaria.domain.Carro;
import com.example.unisal.thalia.api_concessionaria.repos.CarroRepository;

import jakarta.validation.Valid;

// Indica que esta classe será responsável pelos endpoints da API
@RestController

// Define o caminho principal para as operações com os carros
@RequestMapping("/carros")
public class CarroController {

    // Repositório utilizado para acessar e manipular os dados no banco
    private final CarroRepository repo;

    // Recebe o repositório por injeção de dependência
    public CarroController(CarroRepository repo) {
        this.repo = repo;
    }

    // Lista todos os veículos cadastrados
    @GetMapping
    public List<Carro> listar() {
        return repo.findAll();
    }

    // Busca um veículo pelo seu ID
    @GetMapping("/{id}")
    public Carro listarPorId(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Carro não encontrado"));
    }

    // Cadastra um novo veículo e gera seu ID automaticamente
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Carro salvar(@Valid @RequestBody Carro carro) {
        carro.setId(null);
        return repo.save(carro);
    }

    // Atualiza os dados de um veículo já cadastrado
    @PutMapping("/{id}")
    public Carro editar(@PathVariable Long id,
            @Valid @RequestBody Carro carro) {

        // Verifica se existe um veículo com o ID informado
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Carro não encontrado");
        }

        carro.setId(id);
        return repo.save(carro);
    }

    // Exclui um veículo pelo seu ID
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {

        // Verifica se o veículo existe antes de excluir
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Carro não encontrado");
        }

        repo.deleteById(id);
    }
}