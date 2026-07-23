import java.util.List;

public class Fine {
    String plateNumber;
    List<Violation> violations;
    int totalAmount;

    public Fine(String plateNumber, List<Violation> violations) {
        this.plateNumber = plateNumber;
        this.violations = violations;
        this.totalAmount = violations.stream().mapToInt(v -> v.amount).sum();
    }

    public void printTicket() {
        System.out.println("Traffic for car " + plateNumber);
        System.out.println("Total amount: " + totalAmount + " EGP");
        System.out.println("Violations:");
        for (Violation v : violations) {
            System.out.println("- " + v.description + " : " + v.amount + " EGP");
        }
        System.out.println();
    }
}