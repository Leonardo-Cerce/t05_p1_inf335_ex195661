package br.unicamp.ic.inf335.t04_inf335_ex195661;

import static org.junit.jupiter.api.Assertions.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class AnuncioBeanTest {

	private ProdutoBean produto;
    private ArrayList<URL> fotos;

    @BeforeEach
    void setUpBeforeEach() throws MalformedURLException {
        produto = new ProdutoBean("Prod001", "Produto 001", "Produto 001", 100.0, "Novo");
        fotos = new ArrayList<>();
        fotos.add(new URL("https://teste.com.br/foto.jpg"));
    }

    @Test
    @DisplayName("Teste Getters / Setters")
    void testeGettersSetters() {

        AnuncioBean anuncio = new AnuncioBean();
        anuncio.setProduto(produto);
        anuncio.setFotosUrl(fotos);
        anuncio.setDesconto(0.1);

        assertNotNull(anuncio);
        assertEquals(produto, anuncio.getProduto());
        assertEquals(fotos, anuncio.getFotosUrl());
        assertEquals(0.1, anuncio.getDesconto());
    }
    
    @Test
    @DisplayName("Teste Construtor + Parâmetros")
    void testeConstrutorParametros() {

        AnuncioBean anuncio = new AnuncioBean(produto, fotos, 0.1);

        assertNotNull(anuncio);
        assertEquals(produto, anuncio.getProduto());
        assertEquals(fotos, anuncio.getFotosUrl());
        assertEquals(0.1, anuncio.getDesconto());
    }
    
    @Test
    @DisplayName("Teste Serial")
    void testeSerial() {

        assertEquals(1L, AnuncioBean.getSerialversionuid());
    }

    @Test
    @DisplayName("Teste getValor: 10%")
    void TesteGetValor10() {

        AnuncioBean anuncio = new AnuncioBean(produto, fotos, 0.1);

        Double valorDesc = anuncio.getValor();

        assertEquals(90.0, valorDesc);
    }

    @Test
    @DisplayName("Teste getValor: 0%")
    void testeGetValor0() {

        AnuncioBean anuncio = new AnuncioBean(produto, fotos, 0.0);

        Double valDesc = anuncio.getValor();

        assertEquals(100.0, valDesc);
    }

    @Test
    @DisplayName("Teste getValor: 100%")
    void testeGetValor100() {

        AnuncioBean anuncio = new AnuncioBean(produto, fotos, 1.0);

        Double valorDesc = anuncio.getValor();

        assertEquals(0.0, valorDesc);
    }
    
    @Test
    @DisplayName("Teste getValor: 150%")
    void testeGetValor150() {

        AnuncioBean anuncio = new AnuncioBean(produto, fotos, 1.5);

        Double valorDesc = anuncio.getValor();

        assertEquals(null, valorDesc);
    }
    
    @Test
    @DisplayName("Teste getValor: -10%")
    void testeGetValorNeg10() {

        AnuncioBean anuncio = new AnuncioBean(produto, fotos, -0.1);

        Double valorDesc = anuncio.getValor();

        assertEquals(null, valorDesc);
    }
    
    @Test
    @DisplayName("Teste getValor: Produto nulo ou lista vazia")
    void testeGetValorNulo() {

        AnuncioBean anuncio = new AnuncioBean(null, fotos, 1.0);

        Double valorDesc = anuncio.getValor();

        assertEquals(null, valorDesc);
    }
}
