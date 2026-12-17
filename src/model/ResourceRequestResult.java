package model;

public class ResourceRequestResult {

    private boolean granted;
    private String message;
    private SafetyResult safetyResult;

    public ResourceRequestResult(boolean granted, String message, SafetyResult safetyResult) {

        this.granted = granted;
        this.message = message;
        this.safetyResult = safetyResult;
    }

    public boolean isGranted() {
        return granted;
    }

    public String getMessage() {
        return message;
    }

    public SafetyResult getSafetyResult() {
        return safetyResult;
    }
}
