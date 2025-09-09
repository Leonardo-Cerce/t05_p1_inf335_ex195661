package br.unicamp.ic.inf335.t04_inf335_ex195661;

import static org.junit.jupiter.api.Assertions.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class AnuncianteBeanTest {

	private AnuncianteBean anunciante;
    private AnuncioBean anuncio1;
    private AnuncioBean anuncio2;
    private AnuncioBean anuncio3;
    private ArrayList<AnuncioBean> anuncios;

    @BeforeEach
    void setUpBeforeEach() throws MalformedURLException {

        anunciante = new AnuncianteBean("Maria João", "123.456.789-00", new ArrayList<>());
        
        ProdutoBean produto1 = new ProdutoBean("Prod001", "Produto 001", "Produto 001", 100.0, "Novo");
        ProdutoBean produto2 = new ProdutoBean("Prod002", "Produto 002", "Produto 002", 100.0, "Novo");
        ProdutoBean produto3 = new ProdutoBean("Prod003", "Produto 003", "Produto 003", 100.0, "Novo");
        
        ArrayList<URL> fotos = new ArrayList<>();
        fotos.add(new URL("https://teste.com.br/foto.jpg"));

        anuncios = new ArrayList<>();
        anuncio1 = new AnuncioBean(produto1, fotos, 0.1);
        anuncio2 = new AnuncioBean(produto2, fotos, 0.2);
        anuncio3 = new AnuncioBean(produto3, fotos, 0.3);
        anuncios.add(anuncio1);
    }
    
    @Test
    @DisplayName("Teste Getters / Setters")
    void testeGettersSetters() {
    	
    	AnuncianteBean anuncianteGS = new AnuncianteBean();
    	
    	anuncianteGS.setNome("João Maria");
    	anuncianteGS.setCPF("987.654.321-00");
    	anuncianteGS.setAnuncios(anuncios);
    	
    	assertNotNull(anuncianteGS);
    	assertEquals("João Maria", anuncianteGS.getNome());
    	assertEquals("987.654.321-00", anuncianteGS.getCPF());
    	assertEquals(anuncios, anuncianteGS.getAnuncios());
    }
    
    @Test
    @DisplayName("Teste Construtor + Parâmetros")
    void testeConstrutorParametros() {
    	
    	AnuncianteBean anuncianteCP = new AnuncianteBean("João Maria", "987.654.321-00", anuncios);
    	
    	assertNotNull(anuncianteCP);
    	assertEquals("João Maria", anuncianteCP.getNome());
    	assertEquals("987.654.321-00", anuncianteCP.getCPF());
    	assertEquals(anuncios, anuncianteCP.getAnuncios());
    }
    
    @Test
    @DisplayName("Teste addAnuncio")
    void testeAddAnuncio() {

        assertEquals(0, anunciante.getAnuncios().size());

        anunciante.addAnuncio(anuncio2);

        assertEquals(1, anunciante.getAnuncios().size());
        assertEquals(anuncio2, anunciante.getAnuncios().get(0));

        anunciante.addAnuncio(anuncio3);

        assertEquals(2, anunciante.getAnuncios().size());
        assertEquals(anuncio3, anunciante.getAnuncios().get(1));
    }

    @Test
    @DisplayName("Teste removeAnuncio")
    void testeRemoveAnuncio() {

        anunciante.addAnuncio(anuncio2);
        anunciante.addAnuncio(anuncio3);

        anunciante.removeAnuncio(0);

        assertEquals(1, anunciante.getAnuncios().size());
        assertEquals(anuncio3, anunciante.getAnuncios().get(0));
    }

    @Test
    @DisplayName("Teste removeAnuncio: Exceções")
    void testeRemoveAnuncioExcecoes() {

        anunciante.addAnuncio(anuncio2);

        assertThrows(IndexOutOfBoundsException.class, () -> {anunciante.removeAnuncio(1);});
        assertThrows(IndexOutOfBoundsException.class, () -> {anunciante.removeAnuncio(-1);});
    }
    
    @Test
    @DisplayName("Teste valorMedioAnuncios")
    void testeValorMedioAnuncios() {

        anunciante.addAnuncio(anuncio2);
        anunciante.addAnuncio(anuncio3);
        
        Double media = anunciante.valorMedioAnuncios();
        
        assertEquals(75.0, media);
    }
    
    @Test
    @DisplayName("Teste valorMedioAnuncios: Nenhum anúncio")
    void valorMedioAnunciosDeveRetornarNaNParaListaVazia() {
        
    	Double media = anunciante.valorMedioAnuncios();
        
    	assertEquals(0.0, media);
    }
}
