import java.util.Arrays;

import algorithm.BankersAlgorithm;
import model.ResourceRequestResult;
import model.SafetyResult;
import model.SystemState;

public class BankersAlgorithmTest {

    public static void main(String[] args) {
        testSafeState();
        testSafeRequest();
        testUnsafeRequest();
        testExceededNeed();
        testInsufficientAvailable();
        testNegativeRequest();
        testUnsafeState();
        System.out.println("All Banker's Algorithm tests passed.");
    }

    private static void testSafeState() {
        SystemState state = classicSafeState();
        SafetyResult result = new BankersAlgorithm(state).checkSafety();

        check(result.isSafe(), "Classic state should be safe");
        check(result.getSafeSequence().size() == 5,
                "Safe sequence should contain every process");
    }

    private static void testSafeRequest() {
        SystemState state = classicSafeState();
        ResourceRequestResult result =
                new BankersAlgorithm(state).requestResources(1, new int[] {1, 0, 2});

        check(result.isGranted(), "P1's valid request should be granted");
        check(result.getSafetyResult().isSafe(),
                "P1's request should leave the system safe");
        check(Arrays.equals(state.getAvailable(), new int[] {2, 3, 0}),
                "Granted request should update available resources");
        check(Arrays.equals(state.getAllocation()[1], new int[] {3, 0, 2}),
                "Granted request should update process allocation");
        check(Arrays.equals(state.getNeed()[1], new int[] {0, 2, 0}),
                "Granted request should update process need");
    }

    private static void testUnsafeRequest() {
        SystemState state = unsafeState();
        int[] before = state.getAvailable().clone();

        ResourceRequestResult result =
                new BankersAlgorithm(state).requestResources(0, new int[] {0, 0, 0});

        check(!result.isGranted(), "Unsafe P0 request should be denied");
        check(result.getSafetyResult() != null,
                "Denied unsafe request should include the safety result");
        check(!result.getSafetyResult().isSafe(),
                "The temporary unsafe state should be detected");
        check(Arrays.equals(state.getAvailable(), before),
                "Denied request should not change available resources");
    }

    private static void testExceededNeed() {
        SystemState state = classicSafeState();
        ResourceRequestResult result =
                new BankersAlgorithm(state).requestResources(0, new int[] {8, 0, 0});

        check(!result.isGranted(), "Request exceeding need should be denied");
        check(result.getSafetyResult() == null,
                "An invalid request should not run a safety check");
    }

    private static void testInsufficientAvailable() {
        SystemState state = classicSafeState();
        ResourceRequestResult result =
                new BankersAlgorithm(state).requestResources(0, new int[] {4, 0, 0});

        check(!result.isGranted(), "Request exceeding available should be denied");
        check(result.getSafetyResult() == null,
                "Insufficient resources should not run a safety check");
    }

    private static void testNegativeRequest() {
        SystemState state = classicSafeState();
        ResourceRequestResult result =
                new BankersAlgorithm(state).requestResources(0, new int[] {-1, 0, 0});

        check(!result.isGranted(), "Negative resources should be denied");
        check(result.getSafetyResult() == null,
                "A negative request should not run a safety check");
    }

    private static void testUnsafeState() {
        SystemState state = unsafeState();

        SafetyResult result = new BankersAlgorithm(state).checkSafety();

        check(!result.isSafe(), "State with no process that can finish should be unsafe");
        check(result.getSafeSequence().size() == 0,
                "Unsafe state should have an empty safe sequence");
    }

    private static SystemState unsafeState() {
        int[][] allocation = {
                {2, 0, 1},
                {1, 2, 0}
        };
        int[][] maximum = {
                {4, 1, 2},
                {3, 3, 1}
        };
        int[] available = {1, 0, 0};

        return new SystemState(2, 3, allocation, maximum, available);
    }

    private static SystemState classicSafeState() {
        int[][] allocation = {
                {0, 1, 0},
                {2, 0, 0},
                {3, 0, 2},
                {2, 1, 1},
                {0, 0, 2}
        };
        int[][] maximum = {
                {7, 5, 3},
                {3, 2, 2},
                {9, 0, 2},
                {2, 2, 2},
                {4, 3, 3}
        };
        int[] available = {3, 3, 2};

        return new SystemState(5, 3, allocation, maximum, available);
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
