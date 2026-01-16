package pl.pjatk;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component // Spring tworzy obiekt RentalService
public class RentalService {

    // Service używa CarStorage (auta) i RentalStorage (wypożyczenia)
    private final CarStorage carStorage;
    private final RentalStorage rentalStorage;

    // Konstruktor - Spring wstrzykuje zależności
    public RentalService(CarStorage carStorage, RentalStorage rentalStorage) {
        this.carStorage = carStorage;
        this.rentalStorage = rentalStorage;
    }

    // --------------------------------------------------
    // WALIDACJA DAT (bez isBefore/isAfter)
    // --------------------------------------------------
    private boolean isDateValid(LocalDate from, LocalDate to) {
        LocalDate today = LocalDate.now();

        // 1) koniec przed początkiem -> błąd
        if (to.compareTo(from) < 0) {
            System.out.println("BŁĄD: data końca jest przed datą startu.");
            return false;
        }

        // 2) start w przeszłości -> błąd
        if (from.compareTo(today) < 0) {
            System.out.println("BŁĄD: data startu nie może być w przeszłości.");
            return false;
        }

        // 3) koniec w przeszłości -> błąd
        if (to.compareTo(today) < 0) {
            System.out.println("BŁĄD: data końca nie może być w przeszłości.");
            return false;
        }

        // jak wszystko OK
        return true;
    }

    // --------------------------------------------------
    // SPRAWDZENIE NAKŁADANIA DAT
    // Kolizja zachodzi, jeśli:
    // newFrom <= oldTo i newTo >= oldFrom
    // --------------------------------------------------
    private boolean overlap(LocalDate newFrom, LocalDate newTo, LocalDate oldFrom, LocalDate oldTo) {
        boolean cond1 = newFrom.compareTo(oldTo) <= 0; // start nowego <= koniec starego
        boolean cond2 = newTo.compareTo(oldFrom) >= 0; // koniec nowego >= start starego
        return cond1 && cond2;
    }

    // --------------------------------------------------
    // SPRAWDZENIE DOSTĘPNOŚCI AUTA DANEGO MODELU
    // --------------------------------------------------
    public boolean isAvailable(String model, LocalDate from, LocalDate to) {

        // 1) sprawdzamy daty
        if (!isDateValid(from, to)) {
            System.out.println("BŁĄD: nie można sprawdzić dostępności - złe daty.");
            return false;
        }

        // 2) szukamy aut danego modelu
        List<Car> carsOfModel = carStorage.findByModel(model);

        // jeśli nie ma żadnego auta tego modelu
        if (carsOfModel.isEmpty()) {
            System.out.println("BŁĄD: brak auta o modelu: " + model);
            return false;
        }

        // 3) sprawdzamy każde auto (czyli każdy VIN)
        for (Car car : carsOfModel) {

            // zakładamy, że auto jest wolne
            boolean free = true;

            // sprawdzamy wszystkie wypożyczenia zapisane w magazynie
            for (Rental rental : rentalStorage.getAll()) {

                // interesują nas tylko wypożyczenia tego samego VIN
                if (!rental.getVin().equalsIgnoreCase(car.getVin())) {
                    continue; // pomijamy inne auta
                }

                // jeśli terminy nachodzą -> auto zajęte
                if (overlap(from, to, rental.getFrom(), rental.getTo())) {
                    free = false;
                    break; // nie ma sensu dalej sprawdzać
                }
            }

            // jeśli znaleźliśmy auto wolne -> dostępne
            if (free) {
                System.out.println("OK: znaleziono wolne auto. VIN=" + car.getVin());
                return true;
            }
        }

        // jeśli żadne auto nie było wolne
        System.out.println("BŁĄD: auto zajęte w podanym terminie.");
        return false;
    }

    // --------------------------------------------------
    // WYPOŻYCZENIE AUTA
    // Zwraca Rental jeśli się uda, albo null jeśli się nie uda
    // --------------------------------------------------
    public Rental rent(String model, LocalDate from, LocalDate to, int clientId) {

        // 1) walidacja dat
        if (!isDateValid(from, to)) {
            System.out.println("BŁĄD: nie można wypożyczyć - niepoprawne daty.");
            return null;
        }

        // 2) szukamy aut danego modelu
        List<Car> carsOfModel = carStorage.findByModel(model);

        // brak aut tego modelu
        if (carsOfModel.isEmpty()) {
            System.out.println("BŁĄD: nie można wypożyczyć - brak auta o modelu: " + model);
            return null;
        }

        // 3) sprawdzamy po kolei auta
        for (Car car : carsOfModel) {

            boolean free = true;

            // sprawdzamy wypożyczenia
            for (Rental rental : rentalStorage.getAll()) {

                // tylko ten sam VIN
                if (!rental.getVin().equalsIgnoreCase(car.getVin())) {
                    continue;
                }

                // konflikt terminów -> zajęte
                if (overlap(from, to, rental.getFrom(), rental.getTo())) {
                    free = false;
                    break;
                }
            }

            // jeśli wolne -> tworzymy wypożyczenie
            if (free) {

                Rental newRental = new Rental(from, to, clientId, car.getVin());

                // zapisujemy wypożyczenie do magazynu
                rentalStorage.save(newRental);

                System.out.println("OK: wypożyczono auto VIN=" + car.getVin() + " dla klienta " + clientId);

                // zwracamy wypożyczenie
                return newRental;
            }
        }

        // jeśli żadne auto nie było wolne
        System.out.println("BŁĄD: nie można wypożyczyć - auto zajęte w podanym terminie.");
        return null;
    }
}
