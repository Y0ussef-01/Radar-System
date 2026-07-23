public class SpeedRule implements Rule {
    private CarType targetType;
    private int maxSpeed;
    private int fee;

    public SpeedRule(CarType targetType, int maxSpeed, int fee) {
        this.targetType = targetType;
        this.maxSpeed = maxSpeed;
        this.fee = fee;
    }
    @Override
    public Violation check(Observation obs) {
        if (obs.type == targetType && obs.speed > maxSpeed) {
            return new Violation("speed of " + obs.speed + " exceeded max allowed " + maxSpeed, fee, getRuleId());
        }
        return null;
    }

    @Override
    public String getRuleId() {return targetType + "_Speed_Rule";}
}
