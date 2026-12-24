package macrotracker;

import jakarta.persistence.*;

import java.time.LocalDate;


@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"date", "user_id"}))
public class DailyLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private LocalDate date;

    public DailyLog(){}

    public DailyLog(LocalDate date, User user) {
        this.date = date;
        this.user = user;
    }


    public Long getId(){
        return this.id;
    }

    public LocalDate getDate(){
        return this.date;
    }

    public User getUser(){
        return this.user;
    }


}