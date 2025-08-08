package com.example.demo.controller;

import com.example.demo.model.Produto;
import com.example.demo.repository.ProdutoRepository;
import com.example.demo.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Produto> listar() {
        return service.listarTodos();
    }


    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
       Produto produto = service.buscarPorId(id);
       return ResponseEntity.ok(produto);
    }


    // GET para prdutos com preço maior que o valor passado
    @GetMapping("/preco-maior-que")
    public List<Produto> buscarProdutosComPrecoMaiorQue(@RequestParam Double preco) {
        return service.buscarComPrecoMaiorQue(preco);
    }


    @GetMapping("/ordernar")
    public List<Produto> buscarProdutosOrdenados(@RequestParam(defaultValue = "asc") String order) {
        return service.buscarOrdenados(order);
    }


    @GetMapping("/ordernado-paginado")
    public Page<Produto> buscarProdutosOrdenadosPaginado(@RequestParam(defaultValue = "asc") String order, @RequestParam(defaultValue = "0") int page) {
        return service.buscarProdutosOrdenadosPaginado(order, page);
    }

    @GetMapping("/filtro")
    public List<Produto> buscarProdutoComFiltro(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Double precoMin,
            @RequestParam(required = false) Double precoMax
    ) {
        return service.buscarProdutoComFiltro(nome, precoMin, precoMax);
    }


    @PostMapping
    public ResponseEntity<Produto> adicionarProduto(@Valid @RequestBody Produto produto) {
        return service.adicionarProduto(produto);
    }

    @PutMapping("/{id}")
    public Produto atualizar(@PathVariable Long id, @Valid @RequestBody Produto produto) {
        return service.atualizarProduto(id, produto);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        return service.deletarProduto(id);
    }
}
