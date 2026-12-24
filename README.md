# MacroTracker
`Java 21` `Spring Boot` `Spring Data JPA` `Hibernate` `PostgreSQL` `Flyway` `Docker` `JUnit` `Mockito`

Backend do zapisywania spożytych produktów i liczenia kalorii oraz makroskładników.
Aplikacja pozwala tworzyć użytkowników, dodawać produkty i zapisywać porcje
w dzienniku danego dnia. Udostępnia też dzienne podsumowanie kalorii i makroskładników
oraz oblicza zapotrzebowanie kaloryczne użytkownika (TDEE).

Projekt korzysta z Javy 21, Spring Boot, JPA/Hibernate, PostgreSQL i Flyway.
Baza danych jest uruchamiana przez Docker Compose. API można obsługiwać przez
Swagger UI lub Postmana.

## Uruchomienie

Potrzebne są Java 21 i uruchomiony Docker.
W folderze z `pom.xml` i `docker-compose.yml` uruchom bazę:

```bash
docker compose up -d
```

Uruchom klasę `MacrotrackerApplication` przyciskiem Run.

Dokumentacja API jest dostępna pod adresem:
http://localhost:8080/swagger-ui/index.html

## Korzystanie z API

1. Utwórz użytkownika przez `POST /rejestracja`.
2. Dodaj produkt przez `POST /dodaj-produkt` — wartości odżywcze dotyczą 100 g.
3. Zapisz porcję przez `POST /dodaj-porcje`, podając nazwę produktu, wagę w gramach
   i ID użytkownika w polu `id`.
4. Sprawdź dzisiejsze podsumowanie przez `GET /podsumowanie?userId=1`
   lub TDEE przez `GET /moje-tdee?userId=1`, używając ID utworzonego użytkownika.

## Testy

W IntelliJ IDEA otwórz panel Maven, rozwiń Lifecycle i kliknij dwukrotnie test.

Testy można również uruchomić z terminala poleceniem `mvn test`
(po zainstalowaniu Mavena).


Testy obejmują obliczanie BMR, obsługę nieistniejącego produktu przy dodawaniu
porcji, zapis i wyszukiwanie produktu w bazie oraz dodawanie produktu przez API.