package it.esercizio;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class ContoBancarioTest {
    // prendo un rifermento a contoBancario
    ContoBancario conto;

    // questo blocco viene eseguito prima di ogni test e crea un nuovo conto bancario, cosi ogni test parte dallo stesso stato
    @BeforeEach
    void setUp(){
        conto = new ContoBancario("Giuseppe Bazzarelli", 100);
    }

    //test 1: il costruttore valido
    @Test
    void costruttoreValido(){
        assertEquals("Giuseppe Bazzarelli", conto.getTitolare());
        assertEquals(100, conto.getSaldo());
    }

    //test 2: costruttore con saldo negativo(mi aspetto un errore e quindi gli passo un esempio sbagliato)
    @Test
    void costruttoreConSaldoNegativo(){
        assertThrows(IllegalArgumentException.class, () -> new ContoBancario("Giuseppe Bazzarelli", -50));
    }

    //test 3: costruttore con titolare vuoto
    @Test
    void costruttoreConTitolareVuoto(){
        assertThrows(IllegalArgumentException.class, ()-> new ContoBancario("", 100));
    }

    //test 4: costruttore con titolare nullo
    @Test
    void costruttoreConTitolareNullo(){
        assertThrows(IllegalArgumentException.class, () -> new ContoBancario(null, 100));
    }

    //test 5: costruttore con titolare con solo spazi
    @Test
    void costruttoreConTitolareConSpazio(){
        assertThrows(IllegalArgumentException.class, () -> new ContoBancario("  ", 100));
    }

    //test 6: il metodo deposita fa aumentare il saldo
    @Test
    void depositaImportoNormale(){
        // calcolo l'importo
        conto.deposita(50);// mi aspetto che sia allora 150 il saldo
        assertEquals(150, conto.getSaldo());
    }
    //test 7: deposita con strumento a parametri per controllare con piu valori per evitare duplicati
    @ParameterizedTest
    @ValueSource(doubles = {0, -1, -50.5})
    void depositaImportiNonValidi(double importo){
        assertThrows(IllegalArgumentException.class, () -> conto.deposita(importo));
    }

    //test 8: il metodo preleva fa prelevare il saldo senza problemi
    @Test
    void prelevaImportoNormale(){
        conto.preleva(20); // saldo = 100 - 20, mi aspetto 80
        assertEquals(80, conto.getSaldo());
    }

    //test 9: il metodo preleva un importo negativo, lancia eccezione
    @Test
    void prelevaImportoNegativo(){
        assertThrows(IllegalArgumentException.class, () -> conto.preleva(-20));
    }

    //test 10: il metodo preleva un importo pari a zero, lancia un eccezione
    @Test
    void prelevaImportoZero(){
        assertThrows(IllegalArgumentException.class, () -> conto.preleva(0));
    }

    //test 11: il metodo preleva con un importo maggiore del saldo
    @Test
    void prelevaImportoMaggioreDelSaldo(){
        assertThrows(IllegalStateException.class, () -> conto.preleva(120));
        // qua controllo che il saldo non sia stato toccato
        assertEquals(100, conto.getSaldo());
    }

    //test 12: il metodo preleva con un importo pari al saldo
    @Test
    void prelevaTuttoIlSaldo(){
        // controllo se effettivamente il saldo sia pari a 0
        conto.preleva(100);
        assertEquals(0, conto.getSaldo());
    }

    //test 13: controllo che effettivamente i soldi sono stati trasferiti in un nuovo conto
    @Test
    void trasferisciSaldoNormale(){
        ContoBancario conto2 = new ContoBancario("Mario Rossi", 50); // creo un nuovo conto
        // trasferisco del denaro da un conto all'altro
        conto.trasferisci(conto2, 30);
        // ora controllo entrambi i saldi
        assertEquals(80, conto2.getSaldo());
        assertEquals(70, conto.getSaldo());
    }

    //test 14: trasferisco denaro su un destinatario nullo
    @Test
    void trasferisciConDestinatarioNullo(){
        assertThrows(IllegalArgumentException.class, () -> conto.trasferisci(null, 30));
    }

    //test 15: trasferisco denaro senza saldo sufficiente
    @Test
    void trasferiscoConSaldoInsufficiente(){
        ContoBancario c2 = new ContoBancario("Mario Rossi", 20);
        assertThrows(IllegalStateException.class, () -> conto.trasferisci(c2, 250)); // cerco di trasferire piu di quello  che ho
        assertEquals(100, conto.getSaldo());
        assertEquals(20, c2.getSaldo());
    }

    //test 16: applico un interesse normale
    @Test
    void applicaInteresseNormale(){
        conto.applicaInteresse(10); // il 10% di 100 è 10
        assertEquals(110, conto.getSaldo(), 0.001); // mi aspetto il saldo piu l'interesse
    }

    //test 17: percentuale negativa
    @Test
    void applicaInteresseNegativo(){
        assertThrows(IllegalArgumentException.class, () -> conto.applicaInteresse(-5));
    }

    //test 18: percentuale uguale a zero, quindi il saldo non deve cambiare
    @Test
    void applicaInteresseZero(){
        conto.applicaInteresse(0);
        assertEquals(100, conto.getSaldo(), 0.001);
    }
}
