import java.time.LocalDate;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Radar radar = new Radar();

        radar.addRule(new SeatBeltRule());
        radar.addRule(new SpeedRule(CarType.PRIVATE, 80, 300));
        radar.addRule(new SpeedRule(CarType.TRUCK, 60, 500));

        System.out.println("--- Processing Live Observations ---\n");

        Observation obs1 = new Observation("ABC1234", LocalDate.now(), CarType.PRIVATE, 94, false);
        radar.processObservation(obs1);

        Observation obs2 = new Observation("XYZ9999", LocalDate.now(), CarType.TRUCK, 75, true);
        radar.processObservation(obs2);

        Observation obs3 = new Observation("NOL888", LocalDate.now(), CarType.PRIVATE, 70, true);
        radar.processObservation(obs3);

        radar.getAllPossibleFines();
        radar.printViolatedRulesCount();
    }
}