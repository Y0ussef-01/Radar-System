import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Radar {
    private List<Rule> rules = new ArrayList<>();
    private List<Fine> fines = new ArrayList<>();
    private Map<String, Integer> ruleViolation = new HashMap<>();

    public void addRule(Rule rule) {
        rules.add(rule);
    }
    public void processObservation(Observation obs) {
        List<Violation> obsViolations = new ArrayList<>();

        for (Rule rule : rules) {
            Violation v = rule.check(obs);
            if (v != null) {
                obsViolations.add(v);
                ruleViolation.put(rule.getRuleId(), ruleViolation.getOrDefault(
                        rule.getRuleId(), 0) + 1);
            }
        }

        if (!obsViolations.isEmpty()) {
            Fine fine = new Fine(obs.plateNumber, obsViolations);
            fines.add(fine);
            fine.printTicket();
        }
    }
    public void getAllPossibleFines() {
        System.out.println("=== All Issued Fines ===");
        for (Fine fine : fines) {
            System.out.println("Plate: " + fine.plateNumber + " | Total: " + fine.totalAmount + " EGP");
        }
        System.out.println();
    }
    public void printViolatedRulesCount() {
        System.out.println("=== Violated Rule Analytics ===");
        for (Map.Entry<String, Integer> entry : ruleViolation.entrySet()) {
            System.out.println("Rule: " + entry.getKey() + " | Violations Count: " + entry.getValue());
        }
        System.out.println();
    }

}
