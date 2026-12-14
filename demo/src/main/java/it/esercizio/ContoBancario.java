package it.esercizio;

public class ContoBancario {
    private final String titolare;
    private double saldo;

    // test fatti ok
    public ContoBancario(String titolare, double saldoIniziale) {
        if (titolare == null || titolare.isBlank()) {
            throw new IllegalArgumentException("Titolare non valido");
        }
        if (saldoIniziale < 0) {
            throw new IllegalArgumentException("Saldo iniziale negativo");
        }
        this.titolare = titolare;
        this.saldo = saldoIniziale;
    }

    public String getTitolare() { return titolare; }

    public double getSaldo() { return saldo; }

    // test fatti ok
    public void deposita(double importo) {
        if (importo <= 0) {
            throw new IllegalArgumentException("Importo non valido");
        }
        saldo += importo;
    }

    // test fatti ok
    public void preleva(double importo) {
        if (importo <= 0) {
            throw new IllegalArgumentException("Importo non valido");
        }
        if (importo > saldo) {
            throw new IllegalStateException("Fondi insufficienti");
        }
        saldo -= importo;
    }

    // test fatti ok
    public void trasferisci(ContoBancario destinazione, double importo) {
        if (destinazione == null) {
            throw new IllegalArgumentException("Destinazione nulla");
        }
        this.preleva(importo);
        destinazione.deposita(importo);
    }

    public void applicaInteresse(double percentuale) {
        if (percentuale < 0) {
            throw new IllegalArgumentException("Percentuale negativa");
        }
        saldo += saldo * percentuale / 100;
    }
}