package com.auth.appproduto.service;

import com.auth.appproduto.model.Produto;
import com.auth.appproduto.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.function.Supplier;

@Service
public class ProduceService {

    private final ProdutoRepository repository;

    public ProduceService(ProdutoRepository repository) {
        this.repository = repository;
    }

    // READ - listar todos
    public List<Produto> listarTodos() {
        return repository.findAll();
    }

    // READ - buscar por ID
    public Produto buscarPorId(Long id) {
        Supplier<NoSuchElementException> ex =
                () -> new NoSuchElementException("Produto não encontrado: " + id);
        return repository.findById(id).orElseThrow(ex);
    }

    // CREATE
    public Produto criar(Produto produto) {
        return repository.save(produto);
    }

    // UPDATE
    public Produto atualizar(Long id, Produto dados) {
        Produto produto = buscarPorId(id);
        produto.setNome(dados.getNome());
        produto.setPreco(dados.getPreco());
        produto.setDescricao(dados.getDescricao());
        return repository.save(produto);
    }

    // DELETE
    public void deletar(Long id) {
        buscarPorId(id); // valida existência antes
        repository.deleteById(id);
    }

    // Busca por nome
    public List<Produto> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }
}