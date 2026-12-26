package macrotracker;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Tag(name = "MacroTracker API", description = "Zarządzanie produktami, użytkownikami i dziennikiem posiłków.")
@RestController
public class MacroController {

    private final ProductService productService;
    private final PortionService portionService;
    private final DailyLogService dailyLogService;
    private final UserService userService;

    public MacroController(ProductService productService, PortionService portionService, DailyLogService dailyLogService, UserService userService){
        this.productService = productService;
        this.portionService = portionService;
        this.dailyLogService = dailyLogService;
        this.userService = userService;
    }


    @Operation(
            summary = "Zwraca TDEE użytkownika",
            description = "Zwraca TDEE konkretnego użytkownika"
    )

    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Znaleziono i zwrócono TDEE użytkownika"),
            @ApiResponse(responseCode = "404", description = "Nie znaleziono użytkownika o podanym ID"),
            @ApiResponse(responseCode = "400", description = "Brak parametru userId lub nieprawidłowa wartość")
    })

    @GetMapping("/moje-tdee")
    public ResponseEntity<?> getMyTdee(@RequestParam Long userId){

        User user = userService.findById(userId);

        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Nie ma uzytkownika o id: " + userId);
        }

        return ResponseEntity.status(HttpStatus.OK).body(new TdeeResponse(user.getName(), user.calculateTDEE()));
    }



    @Operation(
            summary = "Zwraca listę produktów",
            description = "Zwraca listę wszystkich produktów w bazie danych"
    )

    @ApiResponse(responseCode = "200", description = "Zwrócono listę produktów")

    @GetMapping("/produkty")
    public ResponseEntity<List<ProductResponse>> showDataBase(){
        List<Product> products = productService.findAll();
        List<ProductResponse> responses = new ArrayList<>();
        for (Product p : products) {
            responses.add(ProductResponse.toDto(p));
        }

        return ResponseEntity.status(HttpStatus.OK).body(responses);
    }


    @Operation(
            summary = "Szuka produktu",
            description = "Szuka produktu w bazie danych po jego nazwie"
    )

    @ApiResponses({
            @ApiResponse(responseCode = "400", description = "Brak wymaganego parametru name"),
            @ApiResponse(responseCode = "200", description = "Znaleziono i zwrócono produkt"),
            @ApiResponse(responseCode = "404", description = "Nie znaleziono produktu o podanej nazwie")
    })

    @GetMapping("/szukaj-produktu")
    public ResponseEntity<?> findProduct(@RequestParam String name) {
        Product found = productService.findByName(name);

        if (found != null) {
            return ResponseEntity.status(HttpStatus.OK).body(ProductResponse.toDto(found));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Nie znaleziono produktu o nazwie: " + name);
        }
    }


    @Operation(
            summary = "Zwraca podsumowanie dnia użytkownika",
            description = "Zwraca spożyte kalorie, białko, węglowodany i tłuszcz z dzisiejszego dnia dla wskazanego użytkownika"
    )

    @ApiResponses({
            @ApiResponse(responseCode = "404", description = "Nie znaleziono użytkownika o podanym ID"),
            @ApiResponse(responseCode = "200", description = "Znaleziono i zwrócono podsumowanie użytkownika"),
            @ApiResponse(responseCode = "400", description = "Brak parametru userId lub nieprawidłowa wartość")
    })

    @GetMapping("/podsumowanie")
    public ResponseEntity<?> getTodaySummary(@RequestParam Long userId){


        User user = userService.findById(userId);

        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Nie istnieje taki uzytkownik o id: " + userId);
        }

        LocalDate today = LocalDate.now();

        DailyLog todayLog = dailyLogService.findByDateAndUser(today, user);

        if (todayLog == null){
            return ResponseEntity.status(HttpStatus.OK).body(new SummaryResponse(0, 0, 0, 0));
        }

        List<Portion> todaysPortions = portionService.findByDailyLog(todayLog);

        double calories = 0;
        double protein = 0;
        double carbohydrates = 0;
        double fat = 0;

        for (Portion p : todaysPortions) {
            calories += p.getActualCalories();
            protein += p.getActualProtein();
            carbohydrates += p.getActualCarbohydrates();
            fat += p.getActualFat();
        }

        return ResponseEntity.status(HttpStatus.OK).body(new SummaryResponse(calories, protein, carbohydrates, fat));
    }



    @Operation(
            summary = "Dodaj nowy produkt",
            description = "Tworzy nowy produkt w bazie danych i zwraca go wraz z nadanym ID, nazwa produktu nie może się powtarzać"
    )

    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Produkt został utworzony"),
            @ApiResponse(responseCode = "400", description = "Nieprawidłowe dane wejściowe"),
            @ApiResponse(responseCode = "409", description = "Produkt o takiej nazwie już istnieje")
    })

    @PostMapping("/dodaj-produkt")
    public ResponseEntity<?> addNewProduct(@Valid @RequestBody ProductRequest request){
        Product newProduct = productService.createProduct(request.getName(),
                request.getProtein(),
                request.getCarbohydrates(),
                request.getFat(),
                request.getCaloriesPer100g()
        );

        if (newProduct == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Produkt o takiej nazwie już istnieje");
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(ProductResponse.toDto(newProduct));

    }

    @Operation(
            summary = "Dodaj nową porcję",
            description = "Szuka użytkownika po jego ID, następnie na jego podstawie dodaje mu porcję"
    )

    @ApiResponses({
            @ApiResponse(responseCode = "404", description = "Brak użytkownika o podanym ID lub brak produktu o podanej nazwie"),
            @ApiResponse(responseCode = "201", description = "Porcja została dodana do dziennika użytkownika"),
            @ApiResponse(responseCode = "400", description = "Nieprawidłowe dane wejściowe")
    })

    @PostMapping("/dodaj-porcje")
    public ResponseEntity<?> addPortion(@Valid @RequestBody PortionRequest request) {
        User user = userService.findById(request.getId());

        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Nie ma takiego użytkownika o id: "  + request.getId());
        }

        Portion newPortion = portionService.addPortion(request.getProductName(), request.getWeight(), user);

        if (newPortion == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Nie ma w bazie danych produktu o nazwie: " + request.getProductName());
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(PortionResponse.toDto(newPortion));

    }


    @Operation(summary = "Usuń porcję z dziennika")

    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Usunięto porcję"),
            @ApiResponse(responseCode = "400", description = "Brak lub błędny parametr portionId"),
            @ApiResponse(responseCode = "404", description = "Nie znaleziono porcji")
    })

    @DeleteMapping("/porcje")
    public ResponseEntity<Void> deletePortion(@RequestParam Long portionId) {

        boolean deleted = portionService.deletePortion(portionId);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }


    @Operation(
            summary = "Rejestracja użytkownika",
            description = "Tworzy nowego użytkownika i zwraca go z nadanym ID"
    )

    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Użytkowik został dodany"),
            @ApiResponse(responseCode = "400", description = "Nieprawidłowe dane wejściowe")
    })

    @PostMapping("/rejestracja")
    public ResponseEntity<UserResponse> registerUser(@Valid @RequestBody UserRequest request){
        User newUser = userService.createUser(request.getName(),
                request.getWeightKg(),
                request.getHeightCm(),
                request.getAge(),
                request.getGender(),
                request.getActivityLevel()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(UserResponse.toDto(newUser));
    }


    @Operation(
            summary = "Zwraca listę użytkowników",
            description = "Zwraca wszystkich zarejestrowanych użytkowników"
    )

    @ApiResponse(responseCode = "200", description = "Zwrócono listę użytkowników")

    @GetMapping("/uzytkownicy")
    public ResponseEntity<List<UserResponse>> showUsers(){
        List<User> users = userService.findAll();
        List<UserResponse> responses = new ArrayList<>();
        for (User u : users) {
            responses.add(UserResponse.toDto(u));
        }
        return ResponseEntity.status(HttpStatus.OK).body(responses);
    }


}
