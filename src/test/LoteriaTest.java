package tests;

import model.Loteria;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LoteriaTest {

    private static Loteria loteria;

    @BeforeAll
    public static void setInicialValues() {
        loteria = null;

        System.out.println("ANTES DE COMEÇAR OS TESTES");
    }

    @BeforeEach
    public void setUp() {
        loteria = new Loteria();

        System.out.println("ANTES DE CADA TESTE");
    }

    @AfterEach
    public void tearDown() {
        System.out.println("XXXX DEPOIS DE CADA TESTE");
    }

    @AfterAll
    public static void setEndValues() {
        loteria = null;

        System.out.println("DEPOIS DE TODOS OS TESTES XXXX");
    }



    @Test
    public void testValidarApostaListaNula() {
        assertFalse(loteria.validarAposta(null),
                "Aposta com lista nula deve ser inválida");
    }

    @Test
    public void testValidarApostaListaVazia() {
        assertFalse(loteria.validarAposta(new ArrayList<>()),
                "Aposta com lista vazia deve ser inválida");
    }

    @Test
    public void testValidarApostaMenosDeSeis() {
        assertFalse(loteria.validarAposta(List.of(1, 2, 3, 4, 5)),
                "Aposta com menos de 6 números deve ser inválida");
    }

    @Test
    public void testValidarApostaMaisDe15() {
        assertFalse(loteria.validarAposta(List.of(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16)),
                "Aposta com mais de 15 números deve ser inválida");
    }

    @Test
    public void testValidarApostaNumeroMenorQueUm() {
        assertFalse(loteria.validarAposta(List.of(0, 2, 3, 4, 5, 6)),
                "Aposta com número menor que 1 deve ser inválida");
    }

    @Test
    public void testValidarApostaNumeroMaiorQue60() {
        assertFalse(loteria.validarAposta(List.of(61, 2, 3, 4, 5, 6)),
                "Aposta com número maior que 60 deve ser inválida");
    }

    @Test
    public void testValidarApostaNumeroDuplicado() {
        assertFalse(loteria.validarAposta(List.of(5, 5, 10, 20, 30, 40)),
                "Aposta com número duplicado deve ser inválida");
    }

    @Test
    public void testValidarApostaSeisNumerosValidos() {
        assertTrue(loteria.validarAposta(List.of(1, 2, 3, 4, 5, 6)),
                "Aposta com exatamente 6 números válidos deve ser aceita");
    }

    @Test
    public void testValidarApostaQuinzeNumerosValidos() {
        assertTrue(loteria.validarAposta(List.of(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15)),
                "Aposta com exatamente 15 números válidos deve ser aceita");
    }

    @Test
    public void testValidarApostaNumerosNosLimites() {
        assertTrue(loteria.validarAposta(List.of(1, 60, 10, 20, 30, 40)),
                "Aposta com números nos limites (1 e 60) deve ser aceita");
    }



    @Test
    public void testQtdNumerosSorteados() {
        assertEquals(Loteria.NUM_SORTEADOS, loteria.numerosSorteados().size(),
                "O sorteio deve retornar exatamente " + Loteria.NUM_SORTEADOS + " números");
    }

    @Test
    public void testIntervaloNumerosSorteados() {
        for (Integer numero : loteria.numerosSorteados()) {
            assertTrue(numero >= Loteria.NUMERO_MIN && numero <= Loteria.NUMERO_MAX,
                    "Número fora do intervalo permitido (1-60): " + numero);
        }
    }

    @Test
    public void testNumerosSorteadosNaoDuplicados() {
        List<Integer> sorteados = loteria.numerosSorteados();
        long distintos = sorteados.stream().distinct().count();
        assertEquals(sorteados.size(), distintos,
                "O sorteio não deve conter números duplicados");
    }



    @Test
    public void testSomaAcertosTodos() {
        assertEquals(6, loteria.somaAcertos(List.of(1, 2, 3, 4, 5, 6), List.of(1, 2, 3, 4, 5, 6)),
                "Deve retornar 6 quando todos os números apostados coincidirem com os sorteados");
    }

    @Test
    public void testSomaAcertosNenhum() {
        assertEquals(0, loteria.somaAcertos(List.of(1, 2, 3, 4, 5, 6), List.of(7, 8, 9, 10, 11, 12)),
                "Deve retornar 0 quando nenhum número apostado coincidir com os sorteados");
    }

    @Test
    public void testSomaAcertosMetade() {
        assertEquals(3, loteria.somaAcertos(List.of(1, 2, 3, 4, 5, 6), List.of(1, 2, 3, 7, 8, 9)),
                "Deve retornar 3 quando apenas metade dos números apostados coincidir com os sorteados");
    }



    @Test
    public void testPremioSeisAcertos() {
        assertEquals(100.0, loteria.premio(6, 100.0),
                "Com 6 acertos deve retornar 100% do valor apostado");
    }

    @Test
    public void testPremioCincoAcertos() {
        assertEquals(20.0, loteria.premio(5, 100.0),
                "Com 5 acertos deve retornar 20% do valor apostado");
    }

    @Test
    public void testPremioQuatroAcertos() {
        assertEquals(5.0, loteria.premio(4, 100.0),
                "Com 4 acertos deve retornar 5% do valor apostado");
    }

    @Test
    public void testPremioTresAcertos() {
        assertEquals(0.0, loteria.premio(3, 100.0),
                "Com 3 acertos não deve haver prêmio");
    }

    @Test
    public void testPremioZeroAcertos() {
        assertEquals(0.0, loteria.premio(0, 100.0),
                "Com 0 acertos não deve haver prêmio");
    }



    @Test
    public void testApostarNenhumNumero() {
        assertEquals(0.0, loteria.apostar(null, 100.0),
                "Aposta com lista nula deve retornar 0.0");
    }

    @Test
    public void testApostarListaVazia() {
        assertEquals(0.0, loteria.apostar(new ArrayList<>(), 100.0),
                "Aposta com lista vazia deve retornar 0.0");
    }

    @Test
    public void testApostarInvalido() {
        assertEquals(0.0, loteria.apostar(List.of(0, 2, 3, 4, 5, 6), 100.0),
                "Aposta com número inválido deve retornar 0.0");
    }

    @Test
    public void testApostarRetornoNoIntervalo() {
        double valorApostado = 100.0;
        double resultado = loteria.apostar(List.of(1, 2, 3, 4, 5, 6), valorApostado);
        assertTrue(resultado >= 0.0 && resultado <= valorApostado,
                "O retorno da aposta deve estar entre 0.0 e o valor apostado");
    }

    @Test
    public void testApostarSemExcecao() {
        assertDoesNotThrow(() -> loteria.apostar(List.of(1, 2, 3, 4, 5, 6), 100.0),
                "Uma aposta válida não deve lançar exceção");
    }
}