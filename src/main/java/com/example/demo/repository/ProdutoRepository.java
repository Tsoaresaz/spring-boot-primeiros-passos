package com.example.demo.repository;

import com.example.demo.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    // Retorna produtos com preço maior que
    @Query("SELECT p FROM Produto p WHERE p.preco > :preco")
    List<Produto> findProdutosComPrecoMaiorQue(@Param("preco") Double preco);

    @Query("SELECT p FROM Produto p WHERE " +
            "(:nome IS NULL OR LOWER(p.nome) LIKE LOWER(CONCAT('%', :nome, '%'))) AND " +
            "(:precoMin IS NULL OR p.preco >= :precoMin) AND " +
            "(:precoMax IS NULL OR p.preco <= :precoMax)")
    List<Produto> findByFiltro(
            @Param("nome") String nome,
            @Param("precoMin") Double precoMin,
            @Param("precoMax") Double precoMax
    );
}
