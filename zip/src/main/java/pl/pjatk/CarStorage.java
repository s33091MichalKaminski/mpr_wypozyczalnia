package pl.pjatk;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component // Spring tworzy obiekt CarStorage automatycznie
public class CarStorage {

    // Lista przechowuje samochody w magazynie (nasza baza danych w pamięci)
    private final List<Car> cars = new ArrayList<>();

    // Konstruktor - dodajemy kilka aut na start, żeby było co testować
    public CarStorage() {
        cars.add(new Car("Audi", "RS3", "AUDI001", "Sport"));
        cars.add(new Car("Citroen", "C4", "CIT001", "Standard"));
        cars.add(new Car("BMW", "Seria 5", "BMW001", "Premium"));
        cars.add(new Car("Opel", "Corsa", "OPEL001", "Standard"));
        cars.add(new Car("Mercedes-Benz","S Klasa","MERO001", "Premium"));
        cars.add(new Car("Mercedes-Benz","E Klasa","MER0002", "Premium"));
        cars.add(new Car("BMW","Seria 8","BMO002", "Sport"));
        cars.add(new Car("FIAT","Sejczento Sport","FIA069", "Prestiż wsi"));

    }

    // Zwraca wszystkie auta w magazynie
    public List<Car> getAll() {
        return cars;
    }

    // Szukanie aut po modelu (np. "C4")
    public List<Car> findByModel(String model) {

        // Tworzymy pustą listę wyników
        List<Car> result = new ArrayList<>();

        // Przechodzimy po wszystkich autach
        for (Car car : cars) {

            // Jeśli model pasuje (ignorujemy wielkość liter)
            if (car.getModel().equalsIgnoreCase(model)) {
                result.add(car); // dodajemy auto do wyników
            }
        }

        // Zwracamy listę dopasowanych aut
        return result;
    }
}
