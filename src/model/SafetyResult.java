package model;

import java.util.List;

public class SafetyResult {

    private boolean safe;
    private List<Integer> safeSequence;

    public SafetyResult(boolean safe, List<Integer> safeSequence) {
        this.safe = safe;
        this.safeSequence = safeSequence;
    }

    public boolean isSafe() {
        return safe;
    }

    public List<Integer> getSafeSequence() {
        return safeSequence;
    }
}
