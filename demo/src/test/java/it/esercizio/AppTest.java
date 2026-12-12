package it.esercizio;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for simple App.
 */
public class AppTest
{   App app = new App();

    @Test // diciamo a junit che questo è un test
    void sommaDueNumeriPositivi(){
        assertEquals(5, app.somma(2, 3)); // la somma deve essere uguale al valore che si aspetta il test
    }

    @Test
    void dividiDueNumeri(){
        assertEquals(5, app.dividi(10, 2)); //divide per un numero intero
        }

    @Test
    void dividiPerZero(){
        assertThrows(IllegalArgumentException.class, () -> app.dividi(5, 0)); // qua si aspetta che fallisca
    }

}