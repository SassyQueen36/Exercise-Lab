package it.esercizio;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class BancaTest {
    Banca banca;
    ContoBancario conto;

    @BeforeEach
    void setUp(){
        banca = new Banca("Fossetta");
        banca.apriConto("Simone", 36);
        //conto = banca.getConto("Simone");
    }

    // test 1: il nome è valido
    @Test
    void nomeBancaNormale(){
        assertEquals("Fossetta", banca.getNome());
    }

    //test 2: il nome è spazio o nullo
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "  ", "\t", "\n"})
    void nomeBancaNonValido(String value){
        assertThrows(IllegalArgumentException.class, () -> new Banca(value));
    }

    // test 3:
    @Test
    void apriContoDuplicato(){
        assertThrows(IllegalArgumentException.class, () -> banca.apriConto("Simone", 23));
    }

    // test 4
    @Test
    void apriContoNormale(){
        banca.apriConto("Giuseppe", 0);
        conto = banca.getConto("Giuseppe");
        assertEquals("Giuseppe", conto.getTitolare());
        assertEquals(0, conto.getSaldo());
    }

    //test 5: titolare di un conto non esistente
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "  ","\t","\n"})
    void restituisciContoInesistente(String value){
        assertThrows(NoSuchElementException.class, () -> banca.getConto(value));
    }

    // test 6:
    @Test
    void chiudiContoConSaldoMaggioreDiZero(){
        assertThrows(IllegalStateException.class,() -> banca.chiudiConto("Simone"));
    }

    // test 7
    @Test
    void chiudiContoConSaldoZero(){
        banca.prelevaDaConto("Simone", 36);
        assertDoesNotThrow(() -> banca.chiudiConto("Simone")); // qua verifico che non lanci eccezione dopo aver chiuso il conto
        assertThrows(NoSuchElementException.class, () -> banca.getConto("Simone"));
    }

    // test 8: limite prelievo superato
    @Test
    void prelevaDalContoConImportoSuperioreAlLimite(){
        assertThrows(IllegalArgumentException.class, () -> banca.prelevaDaConto("Simone", 1001));
    }

    //test 9: prelievo adnato a buon fine
    @Test
    void prelevaDalContoCOnImportoNelLimite(){
        assertDoesNotThrow(() -> banca.prelevaDaConto("Simone", 2));
        assertEquals(34, banca.getConto("Simone").getSaldo());
    }

    //tets 10: bonifoco dallo stesso conto
    @Test
    void bonificoProvenienteDalloStessoConto(){
        assertThrows(IllegalArgumentException.class, () -> banca.bonifico("Simone", "Simone", 25));
    }

    // test 11: bonifico con importi negativo
    @ParameterizedTest
    @ValueSource(doubles = {-10, 0})
    void bonificoConImportoErrato(double value){
        banca.apriConto("Giuseppe", 28);
        assertThrows(IllegalArgumentException.class, () -> banca.bonifico("Simone", "Giuseppe", value));
    }

    // test 12: bonifico andato a buon fine
    @Test
    void bonificoConImportoGiusto(){
        banca.apriConto("Giuseppe", 28);
        assertDoesNotThrow(() -> banca.bonifico("Simone", "Giuseppe", 2));
        assertEquals(30, banca.getConto("Giuseppe").getSaldo());
    }

    // test 13: bonifico con importo + commissione maggiore del saldo
    @Test
    void bonificoCOnImportoMaggioreDelSaldo(){
        banca.apriConto("Giuseppe", 28);
        assertThrows(IllegalStateException.class, () -> banca.bonifico("Simone", "Giuseppe", 36));

        assertEquals(36, banca.getConto("Simone").getSaldo());
        assertEquals(28, banca.getConto("Giuseppe").getSaldo());
    }

    // test 14: nessun conto piu ricco
    @Test
    void contoPiuRiccoInesistente(){
        banca.prelevaDaConto("Simone", 36);
        banca.chiudiConto("Simone");

        assertThrows(IllegalStateException.class, () -> banca.contoPiuRicco());
    }

    @Test
    void contoPiuRiccoPresente(){
        //banca.apriConto("Giuseppe", 28);
        banca.apriConto("Luigi", 100000);
        assertEquals(banca.getConto("Luigi"), banca.contoPiuRicco());
    }



}
