package com.example.demo.controller;
import com.example.demo.model.Produto;

import com.example.demo.service.ProdutoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/produtos") // Mapeamento para a versão 1
@Tag(name = "Produtos V1", description = "Endpoints para gerenciamentos de produtos da loja")
public class ProdutoControllerV1 {

    private final ProdutoService service;

    public ProdutoControllerV1(ProdutoService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Buscar produtos", description = "Lista todos os produtos cadastrados")
    public List<Produto> listar() {
        return service.listarTodos();
    }


    @GetMapping("/{id}")
    @Operation(summary = "Busca um produto por ID", description = "Retorna os detalhes de um produto especifico com base no seu ID")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
       Produto produto = service.buscarPorId(id);
       return ResponseEntity.ok(produto);
    }


    // GET para prdutos com preço maior que o valor passado
    @GetMapping("/preco-maior-que")
    public List<Produto> buscarProdutosComPrecoMaiorQue(
           @Parameter(description = "Passe o precço do produto sem vérgula Ex.: ?preco=3999.99") @RequestParam Double preco
    ) {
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
           @Parameter(description = "Nome do produto para buscar") @RequestParam(required = false) String nome,
           @Parameter(description = "Preço mínimo do produto") @RequestParam(required = false) Double precoMin,
           @Parameter(description = "Preço máximo do produto") @RequestParam(required = false) Double precoMax
    ) {
        return service.buscarProdutoComFiltro(nome, precoMin, precoMax);
    }


    @PostMapping
    @Operation(summary = "Adiciona um novo produto")
    public ResponseEntity<Produto> adicionarProduto(
            @Valid @RequestBody Produto produto
    ) {
        return service.adicionarProduto(produto);
    }


    @PutMapping("/{id}")
    public Produto atualizarProduto(@PathVariable Long id, @Valid @RequestBody(required = true) Produto dto) {
        log.info("Recebido para atualização: nome={}, preco={}, descricao={}",
                dto.getNome(), dto.getPreco(), dto.getDescricao());
        return service.atualizarProduto(id, dto);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        return service.deletarProduto(id);
    }
}
