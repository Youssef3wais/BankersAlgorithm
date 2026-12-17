
package output;

import model.SystemState;
import model.SafetyResult;
import model.ResourceRequestResult;

public class OutputHandler {

    public void displaySystemState(SystemState state) {

        int processCount = state.getProcessCount();
        int resourceTypeCount = state.getResourceTypeCount();

        System.out.println("\n========== SYSTEM STATE ==========");

        System.out.println("\nAllocation Matrix:");
        displayMatrix(state.getAllocation(), processCount, resourceTypeCount);

        System.out.println("\nMaximum Matrix:");
        displayMatrix(state.getMaximum(), processCount, resourceTypeCount);

        System.out.println("\nNeed Matrix:");
        displayMatrix(state.getNeed(), processCount, resourceTypeCount);

        System.out.println("\nAvailable Resources:");
        displayVector(state.getAvailable(), resourceTypeCount);

        System.out.println("==================================");
    }

    public void displayMatrix(int[][] matrix,
                              int processCount,
                              int resourceTypeCount) {

        System.out.print("     ");

        for (int j = 0; j < resourceTypeCount; j++) {
            System.out.printf("R%-5d", j);
        }

        System.out.println();

        for (int i = 0; i < processCount; i++) {

            System.out.printf("P%-4d", i);

            for (int j = 0; j < resourceTypeCount; j++) {
                System.out.printf("%-6d", matrix[i][j]);
            }

            System.out.println();
        }
    }

    public void displayVector(int[] vector, int resourceTypeCount) {

        for (int j = 0; j < resourceTypeCount; j++) {
            System.out.print("R" + j + ": " + vector[j] + "  ");
        }

        System.out.println();
    }

    public void displaySafetyResult(SafetyResult result) {

        System.out.println("\n========== SAFETY RESULT ==========");

        if (result.isSafe()) {

            System.out.println("System State: SAFE");

            System.out.print("Safe Sequence: ");

            for (int i = 0; i < result.getSafeSequence().size(); i++) {

                System.out.print("P" + result.getSafeSequence().get(i));

                if (i < result.getSafeSequence().size() - 1) {
                    System.out.print(" -> ");
                }
            }

            System.out.println();

        } else {

            System.out.println("System State: UNSAFE");
            System.out.println("No safe sequence exists.");

        }

        System.out.println("===================================");
    }

    public void displayRequestResult(ResourceRequestResult result) {

        System.out.println("\n========== REQUEST RESULT ==========");

        if (result.isGranted()) {
            System.out.println("REQUEST GRANTED");
        } else {
            System.out.println("REQUEST DENIED");
        }

        System.out.println("Reason: " + result.getMessage());

        if (result.getSafetyResult() != null) {

            System.out.println("\nSafety Check After Request:");

            displaySafetyResult(result.getSafetyResult());
        }

        System.out.println("====================================");
    }
}
