import java.time.LocalDate;

public class Observation {
    String plateNumber;
    CarType type;
    int speed;
    boolean SeatBeltFastened;
    LocalDate date;

    public Observation(String plateNumber, LocalDate date, CarType type, int speed, boolean SeatBeltFastened) {
        this.plateNumber=plateNumber;
        this.date=date;
        this.type=type;
        this.speed=speed;
        this.SeatBeltFastened=SeatBeltFastened;
    }
}
