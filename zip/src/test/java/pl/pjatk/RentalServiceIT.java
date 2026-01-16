package pl.pjatk;

// Importujemy adnotację @Test z JUnit (to oznacza metodę testową)
import org.junit.jupiter.api.Test;

// Importujemy @Autowired, żeby Spring wstrzyknął nam obiekt (bean)
import org.springframework.beans.factory.annotation.Autowired;

// Importujemy @SpringBootTest, żeby odpalić cały kontekst Spring Boot (test integracyjny)
import org.springframework.boot.test.context.SpringBootTest;

// Importujemy LocalDate do tworzenia dat
import java.time.LocalDate;

// Importujemy AssertJ do asercji (sprawdzania wyników)
import static org.assertj.core.api.Assertions.assertThat;

// To jest TEST INTEGRACYJNY:
// Spring odpali całą aplikację i wstrzyknie beany tak jak normalnie.
@SpringBootTest
class RentalServiceIT {

    // Spring automatycznie wstrzyknie obiekt RentalService
    // To oznacza, że tu testujemy "prawdziwy" kod, a nie mock.
    @Autowired
    private RentalService rentalService;

    // Test: czy Spring działa i czy da się wypożyczyć auto
    @Test
    void shouldStartSpringAndRentCar() {

        // model auta, które NA PEWNO istnieje w CarStorage
        String model = "RS3";

        // data startu wypożyczenia
        LocalDate from = LocalDate.of(2026, 2, 20);

        // data końca wypożyczenia
        LocalDate to = LocalDate.of(2026, 2, 22);

        // wykonujemy wypożyczenie (prawdziwy kod z RentalService)
        Rental rental = rentalService.rent(model, from, to, 99);

        // sprawdzamy czy wynik nie jest null -> czyli czy wypożyczenie się udało
        assertThat(rental).isNotNull();
    }
}
