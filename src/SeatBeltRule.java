public class SeatBeltRule implements Rule {
    @Override
    public Violation check(Observation obs) {
        if (!obs.SeatBeltFastened){
            return new Violation("Seatbelt not fastned",100,getRuleId());
        }
        return null;
    }

    @Override
    public String getRuleId() {return "Seatbelt_Rule";}
}
