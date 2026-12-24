package macrotracker;


import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PortionService {

    private final PortionRepository portionRepository;
    private final ProductService productService;
    private final DailyLogService dailyLogService;

    public PortionService(PortionRepository portionRepository, ProductService productService, DailyLogService dailyLogService) {
        this.portionRepository = portionRepository;
        this.productService = productService;
        this.dailyLogService = dailyLogService;
    }


    public List<Portion> findByDailyLog(DailyLog dailyLog) {
        List<Portion> portions = portionRepository.findByDailyLog(dailyLog);
        return portions;
    }

    @Transactional
    public Portion addPortion(String productName, double weight, User user) {
        Product foundProduct = productService.findByName(productName);

        if (foundProduct == null) {
            return null;
        }

        DailyLog todayLog = dailyLogService.getOrCreateLogForDate(LocalDate.now(), user);

        Portion newPortion = new Portion(foundProduct, weight, todayLog);
        return portionRepository.save(newPortion);
    }
}
