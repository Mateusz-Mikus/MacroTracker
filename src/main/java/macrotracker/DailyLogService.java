package macrotracker;


import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class DailyLogService {

    private final DailyLogRepository dailyLogRepository;

    public DailyLogService(DailyLogRepository dailyLogRepository) {
        this.dailyLogRepository = dailyLogRepository;
    }

    public DailyLog findByDateAndUser(LocalDate date, User user) {
        DailyLog dailyLog = dailyLogRepository.findByDateAndUser(date, user);
        return dailyLog;
    }

    public DailyLog getOrCreateLogForDate(LocalDate date, User user) {
        DailyLog dailyLog = dailyLogRepository.findByDateAndUser(date, user);

        if (dailyLog != null) {
            return dailyLog;
        }

        DailyLog newLog = new DailyLog(date, user);
        DailyLog savedLog = dailyLogRepository.save(newLog);
        return savedLog;
    }
}
