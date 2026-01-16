package pl.pjatk;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;

@SpringBootApplication // główna klasa Spring Boot
public class SimpleRentalApplication implements CommandLineRunner {

	// Service jest wstrzykiwany przez Springa
	private final RentalService rentalService;

	public SimpleRentalApplication(RentalService rentalService) {
		this.rentalService = rentalService;
	}

	// start aplikacji
	public static void main(String[] args) {
		SpringApplication.run(SimpleRentalApplication.class, args);
	}

	// kod uruchamiany automatycznie po starcie programu
	@Override
	public void run(String... args) {

		// klient przychodzi i mówi co chce
		int clientId = 2;
		String model = "C4";

		// okres wynajmu (LocalDate.of)
		LocalDate from = LocalDate.of(2026, 2, 14);
		LocalDate to = LocalDate.of(2026, 2, 20);

		// wypisujemy info w konsoli
		System.out.println("Klient " + clientId + " chce: " + model + " od " + from + " do " + to);

		// próbujemy wypożyczyć
		Rental rental = rentalService.rent(model, from, to, clientId);

		// jeśli rental != null to znaczy że się udało
		if (rental != null) {
			System.out.println("ZAPISANO WYPOŻYCZENIE. VIN=" + rental.getVin());
		} else {
			System.out.println("NIE UDAŁO SIĘ WYPOŻYCZYĆ.");
		}
	}
}
