package macrotracker;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface DailyLogRepository extends JpaRepository<DailyLog, Long> {
    DailyLog findByDateAndUser(LocalDate date, User user);

}
