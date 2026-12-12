package it.esercizio;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {}
    public int somma(int a, int b){
        return a + b;
    }

    public int dividi(int a, int b){
        if(b == 0) {throw new IllegalArgumentException("Non si può dividere per 0...");}
        return a/b;
    }
}
