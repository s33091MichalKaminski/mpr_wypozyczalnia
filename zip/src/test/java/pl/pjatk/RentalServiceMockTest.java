package pl.pjatk;

// Importujemy adnotację @Test (to jest test jednostkowy)
import org.junit.jupiter.api.Test;

// Importujemy ExtendWith, żeby podpiąć Mockito do JUnit
import org.junit.jupiter.api.extension.ExtendWith;

// Importy do dat i list
import java.time.LocalDate;
import java.util.List;

// AssertJ - łatwe sprawdzanie wyników
import static org.assertj.core.api.Assertions.assertThat;

// Mockito - when(...).thenReturn(...)
import static org.mockito.Mockito.when;

// Mockito adnotacje
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

// To mówi JUnitowi: uruchom testy z pomocą Mockito
@ExtendWith(MockitoExtension.class)
class RentalServiceMockTest {

    // MOCK = udajemy CarStorage
    // Nie używamy prawdziwego CarStorage, tylko "fałszywy"
    @Mock
    private CarStorage carStorage;

    // MOCK = udajemy RentalStorage
    // Dzięki temu kontrolujemy jakie wypożyczenia "są w bazie"
    @Mock
    private RentalStorage rentalStorage;

    // InjectMocks = Mockito tworzy obiekt RentalService
    // i automatycznie wkłada do niego mocki (carStorage i rentalStorage)
    @InjectMocks
    private RentalService rentalService;

    // ----------------------------------------------------------
    // TEST 1: jeśli auto istnieje i nie ma konfliktu terminów
    // to isAvailable() ma zwrócić TRUE
    // ----------------------------------------------------------
    @Test
    void shouldReturnTrue_whenCarExistsAndNoConflict() {

        // model auta o jaki pyta klient
        String model = "C4";

        // data startu wynajmu
        LocalDate from = LocalDate.of(2026, 2, 20);

        // data końca wynajmu
        LocalDate to = LocalDate.of(2026, 2, 22);

        // MÓWIMY MOCKOWI carStorage:
        // jak ktoś zapyta o model "C4",
        // to zwróć listę z jednym autem (VIN=CIT001)
        when(carStorage.findByModel(model))
                .thenReturn(List.of(new Car("Citroen", "C4", "CIT001", "Standard")));

        // MÓWIMY MOCKOWI rentalStorage:
        // wypożyczenia są puste -> nikt nic nie wynajął
        when(rentalStorage.getAll()).thenReturn(List.of());

        // Wywołujemy metodę z serwisu
        // Sprawdzamy czy auto jest dostępne
        boolean result = rentalService.isAvailable(model, from, to);

        // Spodziewamy się TRUE (auto jest wolne)
        assertThat(result).isTrue();
    }

    // ----------------------------------------------------------
    // TEST 2: jeśli nie ma aut danego modelu
    // to isAvailable() ma zwrócić FALSE
    // ----------------------------------------------------------
    @Test
    void shouldReturnFalse_whenNoCarsOfModel() {

        // model, którego nie ma w magazynie
        String model = "Ferrari";

        // daty poprawne (żeby nie uwalić na walidacji dat)
        LocalDate from = LocalDate.of(2026, 2, 20);
        LocalDate to = LocalDate.of(2026, 2, 22);

        // MÓWIMY MOCKOWI carStorage:
        // jak ktoś zapyta o Ferrari -> zwróć pustą listę
        // czyli nie ma takiego auta w magazynie
        when(carStorage.findByModel(model)).thenReturn(List.of());

        // Wywołujemy metodę serwisu
        boolean result = rentalService.isAvailable(model, from, to);

        // Spodziewamy się FALSE (nie ma takiego auta)
        assertThat(result).isFalse();
    }
}
