package com.example.demo.service;

import com.example.demo.exception.ProdutoNaoEncontradoException;
import com.example.demo.model.Produto;
import com.example.demo.repository.ProdutoRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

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
        Produto novoProduto = produtoRepository.save(produto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoProduto);
    }

    public Produto atualizarProduto(Long id, Produto produto) {

        Produto produtoExiste = produtoRepository.findById(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException("Produto com ID " + id + " não encontrado."));

        // atualiza o produto
        produtoExiste.setNome(produto.getNome());
        produtoExiste.setPreco(produto.getPreco());
        produtoExiste.setDescricao(produto.getDescricao());

        return produtoRepository.save(produtoExiste);

        // modelo usado antes para atualizar
        /*
        Produto atualizado = produtoRepository.findById(id)
                .map(p -> {
                    p.setNome(produto.getNome());
                    p.setPreco(produto.getPreco());
                    p.setDescricao((produto.getDescricao()));
                    return produtoRepository.save(p);
                }).orElse(null);

        return ResponseEntity.ok(atualizado);
        */
    }

    public ResponseEntity<Void> deletarProduto(Long id) {
        produtoRepository.findById(id)
                        .orElseThrow(() -> new ProdutoNaoEncontradoException("Produto de ID " + id + " não encontrado."));

        produtoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
