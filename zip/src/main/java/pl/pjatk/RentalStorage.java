package pl.pjatk;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component // Spring stworzy obiekt automatycznie
public class RentalStorage {

    // Lista przechowuje wszystkie wypożyczenia (jak baza danych)
    private final List<Rental> rentals = new ArrayList<>();

    // Konstruktor - dodajemy jedno wypożyczenie startowe
    // żeby od razu było widać konflikt terminów
    public RentalStorage() {

        rentals.add(new Rental(
                LocalDate.of(2026, 2, 10), // od
                LocalDate.of(2026, 2, 15), // do
                1,                          // klient ID=1
                "CIT001"                    // VIN auta
        ));
    }

    // Zwraca listę wszystkich wypożyczeń
    public List<Rental> getAll() {
        return rentals;
    }

    // Zapisuje nowe wypożyczenie do listy
    public void save(Rental rental) {
        rentals.add(rental);
    }
}
