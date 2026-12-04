# Car Rental Saga

System do obsługi wynajmu samochodów. Po wysłaniu zlecenia aplikacja rezerwuje auto, sprawdza możliwość ubezpieczenia kierowcy przez usługę SOAP i zwraca wynik procesu.

Proces działa asynchronicznie. Za koordynację odpowiada saga oparta na zdarzeniach RabbitMQ, a w razie niepowodzenia wykonywana jest kompensacja, np. zwolnienie rezerwacji lub anulowanie polisy.

## Technologie

- Java 21, Spring Boot i Maven
- Apache Camel
- Apache CXF (SOAP)
- RabbitMQ
- PostgreSQL i Flyway
- React 18, Vite i TypeScript
- Docker Compose

## Uruchomienie

Wymagany jest Docker z Docker Compose.

1. Sklonuj repozytorium.
2. Przygotuj plik środowiskowy:

   ```bash
   cp .env.example .env
   ```

3. Uruchom aplikację:

   ```bash
   docker compose up --build
   ```

Po uruchomieniu:

- aplikacja webowa: http://localhost:3000
- API gateway: http://localhost:8090
- Swagger UI: http://localhost:8090/swagger-ui/index.html
- usługa SOAP: http://localhost:8081/soap-api/service/insurance?wsdl
- panel RabbitMQ: http://localhost:15672

Dane logowania do usług i panelu RabbitMQ należy sprawdzić w `.env.example` oraz konfiguracji Compose.

## Jak działa wynajem

1. Użytkownik wysyła formularz wynajmu.
2. Gateway zapisuje zlecenie ze statusem `PENDING` i publikuje `rental.requested`.
3. Rental Service sprawdza dostępność auta i tworzy rezerwację.
4. Insurance Service wywołuje SOAP, aby sprawdzić warunki i wystawić polisę.
5. Rental Service potwierdza rezerwację albo ją zwalnia.
6. Gateway zapisuje wynik, który można odczytać przez API i frontend.

W przypadku odrzucenia ubezpieczenia lub przekroczenia czasu rezerwacja jest zwalniana. Jeśli polisa została już wystawiona, może zostać anulowana w ramach kompensacji sagi.

## API

Podstawowe operacje:

- `POST /rentals` – utworzenie zlecenia; zwraca `202 Accepted` i `rentalId`.
- `GET /rentals/{id}` – odczyt aktualnego statusu i wyniku wynajmu.

Po utworzeniu zlecenia należy odpytwać endpoint GET, aż status osiągnie wartość końcową: `CONFIRMED`, `REJECTED` lub `FAILED`.

Pełny kontrakt API znajduje się w `contracts/rental-api.yaml`.

## Testy

Testy obejmują m.in. reguły ubezpieczenia, wycenę składki, maszynę stanów sagi oraz scenariusze integracyjne z PostgreSQL i RabbitMQ.

Uruchomienie testów modułu Maven:

```bash
mvn test
```

Testy frontendowe (jeśli skonfigurowane w module):

```bash
cd frontend
npm test
```

## Ograniczenia wersji

- Publikacja zdarzeń odbywa się po zatwierdzeniu transakcji; w tej wersji nie ma wzorca Outbox.
- SOAP Service przechowuje polisy w pamięci procesu, więc dane znikają po jego ponownym uruchomieniu.
- Lista samochodów w formularzu frontendowym jest zdefiniowana po stronie aplikacji i powinna odpowiadać danym początkowym Rental Service.
