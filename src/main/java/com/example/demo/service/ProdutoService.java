package com.example.demo.service;
import com.example.demo.exception.ProdutoNaoEncontradoException;
import com.example.demo.model.Produto;
import com.example.demo.repository.ProdutoRepository;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException("Produto de ID " + id + " não encontrado."));
    }

    public List<Produto> buscarComPrecoMaiorQue(Double preco) {
        return produtoRepository.findProdutosComPrecoMaiorQue(preco);
    }

    public List<Produto> buscarOrdenados(String order) {
        Sort sort = Sort.by(order.equalsIgnoreCase("desc")
                ? Sort.Direction.DESC
                : Sort.Direction.ASC, "preco");

        return produtoRepository.findAll(sort);
    }

    public Page<Produto> buscarProdutosOrdenadosPaginado(String order, int page) {
        Sort sort = order.equalsIgnoreCase("desc")
                ? Sort.by(Sort.Direction.DESC, "preco")
                : Sort.by(Sort.Direction.ASC, "preco");

        Pageable pageable = PageRequest.of(page, 3, sort);

        return produtoRepository.findAll(pageable);
    }

    public List<Produto> buscarProdutoComFiltro(String nome, Double precoMin, Double precoMax) {
        return produtoRepository.findByFiltro(nome, precoMin, precoMax);
    }

    public ResponseEntity<Produto> adicionarProduto(Produto produto) {
        log.info("Salvando novo produto: {}", produto.getNome()); // Log de INFO
        Produto novoProduto = produtoRepository.save(produto);
        log.debug("Produto com ID {} foi salvo com sucesso.", novoProduto.getId()); // Log de DEBUG
        return ResponseEntity.status(HttpStatus.CREATED).body(novoProduto);
    }

    public Produto atualizarProduto(Long id, Produto dto) {

        log.info("Tentando atualizar produto com ID: {}", id);

        Produto produtoExiste = produtoRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Tentativa de atualizar produto inexistente com ID: {}", id);
                    return new ProdutoNaoEncontradoException("Produto com ID " + id + " não encontrado.");
                });

        if (dto.getNome() != null) produtoExiste.setNome(dto.getNome());
        if (dto.getPreco() != null) produtoExiste.setPreco(dto.getPreco());
        if (dto.getDescricao() != null) produtoExiste.setDescricao(dto.getDescricao());

        log.info("Produto com ID {} foi atualizado com sucesso.", id);
        return produtoRepository.save(produtoExiste);
    }

    public ResponseEntity<Void> deletarProduto(Long id) {
        // Loga a tentativa de exclusão
        log.info("Tentando deletar produto com ID: {}", id);
        produtoRepository.findById(id)
                        .orElseThrow(() -> {
                            log.warn("Tentativa de deletar produto inexistente com ID: {}", id);
                            return new ProdutoNaoEncontradoException("Produto de ID " + id + " não encontrado.");
                        });

        try {
            produtoRepository.deleteById(id);
            log.info("Produto com ID {} foi deletado com sucesso.", id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            log.error("Ocorreu um erro inesperado ao deletar o produto de ID {}: {}", id, e.getMessage(), e);
            throw new RuntimeException("Erro interno ao deletar o produto");
        }

    }

}
