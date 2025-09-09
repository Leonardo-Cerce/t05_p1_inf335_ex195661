package br.unicamp.ic.inf335.t04_inf335_ex195661;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ProdutoBeanTest {

    @Test
    @DisplayName("Teste Getters / Setters")
    void testeGettersSetters() {
    	
        ProdutoBean produto = new ProdutoBean();
        
        assertNotNull(produto);

        produto.setCodigo("Prod001");
        produto.setNome("Celular");
        produto.setDescricao("Aifone 19");
        produto.setValor(15000.0);
        produto.setEstado("Novo");
        
        assertEquals("Prod001", produto.getCodigo());
        assertEquals("Celular", produto.getNome());
        assertEquals("Aifone 19", produto.getDescricao());
        assertEquals(15000.0, produto.getValor());
        assertEquals("Novo", produto.getEstado());
    }

    @Test
    @DisplayName("Teste Construtor + Parâmetros")
    void testeConstrutorParametros() {

        ProdutoBean produto = new ProdutoBean("Prod002", "Notebook Gamer", "Notebook RTXD 12050", 12000.0, "Usado");

        assertNotNull(produto);
        assertEquals("Prod002", produto.getCodigo());
        assertEquals("Notebook Gamer", produto.getNome());
        assertEquals("Notebook RTXD 12050", produto.getDescricao());
        assertEquals(12000.0, produto.getValor());
        assertEquals("Usado", produto.getEstado());
    }

    @Test
    @DisplayName("Teste Serial")
    void testeSerial() {

        assertEquals(1L, ProdutoBean.getSerialversionuid());
    }

    @Test
    @DisplayName("Teste compareTo: Maior")
    void testeCompareToMaior() {

        ProdutoBean produtoCaro = new ProdutoBean("Prod003", "Produto Caro", "Produto Caro", 150.0, "Novo");
        ProdutoBean produtoBarato = new ProdutoBean("Prod004", "Produto Barato", "Produto Barato", 100.0, "Novo");

        int result = produtoCaro.compareTo(produtoBarato);

        assertEquals(1, result);
    }

    @Test
    @DisplayName("Teste compareTo: Igual")
    void testeCompareToIgual() {
        
    	ProdutoBean produtoCaro = new ProdutoBean("Prod005", "Produto Caro", "Produto Caro", 150.0, "Novo");
        ProdutoBean produtoBarato = new ProdutoBean("Prod006", "Produto Barato", "Produto Barato", 150.0, "Novo");

        int result = produtoCaro.compareTo(produtoBarato);

        assertEquals(0, result);
    }

    @Test
    @DisplayName("Teste compareTo: Menor")
    void testeCompareToMenor() {

    	ProdutoBean produtoCaro = new ProdutoBean("Prod007", "Produto Caro", "Produto Caro", 150.0, "Novo");
        ProdutoBean produtoBarato = new ProdutoBean("Prod008", "Produto Barato", "Produto Barato", 100.0, "Novo");

        int result = produtoBarato.compareTo(produtoCaro);

        assertEquals(-1, result);
    }
}
