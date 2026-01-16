package pl.pjatk;

// Klasa Car reprezentuje samochód w wypożyczalni.
// To jest MODEL danych - trzyma informacje o aucie.
public class Car {

    // marka samochodu np. Audi
    private String brand;

    // model samochodu np. RS3
    private String model;

    // VIN - unikalny numer auta (jak PESEL auta)
    private String vin;

    // typ / klasa auta np. Standard, Premium, Sport
    private String type;

    // Konstruktor - tworzy obiekt Car z podanymi danymi
    public Car(String brand, String model, String vin, String type) {
        this.brand = brand;
        this.model = model;
        this.vin = vin;
        this.type = type;
    }

    // GETTERY - pozwalają odczytać dane auta

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getVin() {
        return vin;
    }

    public String getType() {
        return type;
    }
}
