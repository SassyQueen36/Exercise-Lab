package it.esercizio;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

public class Banca {
    public static final double LIMITE_PRELIEVO = 1000.0;
    public static final double COMMISSIONE_BONIFICO = 1.5;

    private final String nome;
    private final Map<String, ContoBancario> conti = new HashMap<>();
    private double commissioniIncassate;

    public Banca(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome banca non valido");
        }
        this.nome = nome;
    }

    public String getNome() { return nome; }

    public int numeroConti() { return conti.size(); }

    public double getCommissioniIncassate() { return commissioniIncassate; }

    public void apriConto(String titolare, double saldoIniziale) {
        if (conti.containsKey(titolare)) {
            throw new IllegalArgumentException("Conto già esistente: " + titolare);
        }
        conti.put(titolare, new ContoBancario(titolare, saldoIniziale));
    }

    public ContoBancario getConto(String titolare) {
        ContoBancario conto = conti.get(titolare);
        if (conto == null) {
            throw new NoSuchElementException("Conto non trovato: " + titolare);
        }
        return conto;
    }

    /** Si può chiudere solo un conto con saldo esattamente zero. */
    public void chiudiConto(String titolare) {
        ContoBancario conto = getConto(titolare);
        if (conto.getSaldo() != 0) {
            throw new IllegalStateException("Il saldo deve essere zero per chiudere il conto");
        }
        conti.remove(titolare);
    }

    /** Prelievo allo sportello: massimo LIMITE_PRELIEVO per operazione. */
    public void prelevaDaConto(String titolare, double importo) {
        if (importo > LIMITE_PRELIEVO) {
            throw new IllegalArgumentException("Importo oltre il limite di prelievo");
        }
        getConto(titolare).preleva(importo);
    }

    /** Bonifico tra due conti della banca: l'origine paga anche la commissione. */
    public void bonifico(String da, String a, double importo) {
        if (da.equals(a)) {
            throw new IllegalArgumentException("Origine e destinazione coincidono");
        }
        ContoBancario origine = getConto(da);
        ContoBancario destinazione = getConto(a);
        if (importo <= 0) {
            throw new IllegalArgumentException("Importo non valido");
        }
        if (importo + COMMISSIONE_BONIFICO > origine.getSaldo()) {
            throw new IllegalStateException("Fondi insufficienti per importo e commissione");
        }
        origine.preleva(COMMISSIONE_BONIFICO);
        origine.trasferisci(destinazione, importo);
        commissioniIncassate += COMMISSIONE_BONIFICO;
    }

    public double saldoTotale() {
        return conti.values().stream().mapToDouble(ContoBancario::getSaldo).sum();
    }

    public ContoBancario contoPiuRicco() {
        return conti.values().stream()
                .max(Comparator.comparingDouble(ContoBancario::getSaldo))
                .orElseThrow(() -> new IllegalStateException("Nessun conto presente"));
    }

    public void applicaInteresseATutti(double percentuale) {
        conti.values().forEach(c -> c.applicaInteresse(percentuale));
    }
}