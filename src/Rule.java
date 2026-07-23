public interface Rule {
    Violation check(Observation obs);
    String getRuleId();
}
