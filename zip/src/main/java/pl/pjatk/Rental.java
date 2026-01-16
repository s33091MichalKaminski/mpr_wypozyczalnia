package pl.pjatk;

import java.time.LocalDate;

// Klasa Rental to jedno wypożyczenie.
// Czyli: od kiedy, do kiedy, jaki klient i jaki VIN auta.
public class Rental {

    // data startu wynajmu
    private LocalDate from;

    // data końca wynajmu
    private LocalDate to;

    // ID klienta (np. 101)
    private int clientId;

    // VIN wypożyczonego auta
    private String vin;

    // Konstruktor - tworzymy wypożyczenie
    public Rental(LocalDate from, LocalDate to, int clientId, String vin) {
        this.from = from;
        this.to = to;
        this.clientId = clientId;
        this.vin = vin;
    }

    // GETTERY - odczyt danych wypożyczenia
    public LocalDate getFrom() {
        return from;
    }

    public LocalDate getTo() {
        return to;
    }

    public int getClientId() {
        return clientId;
    }

    public String getVin() {
        return vin;
    }
}
