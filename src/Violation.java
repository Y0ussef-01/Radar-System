public class Violation {
    String description;
    int amount;
    String ruleId;

    public Violation(String description, int amount, String ruleId) {
        this.description = description;
        this.amount = amount;
        this.ruleId = ruleId;
    }

}
