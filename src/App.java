import algorithm.BankersAlgorithm;
import input.InputHandler;
import model.SystemState;
import model.SafetyResult;
import model.ResourceRequestResult;
import output.OutputHandler;

public class App {
    public static void main(String[] args) {

        InputHandler input = new InputHandler();
        OutputHandler output = new OutputHandler();

        // Read initial system information
        SystemState state = input.readSystemState();

        // Create Banker's Algorithm
        BankersAlgorithm algorithm = new BankersAlgorithm(state);

        displayCurrentSystemState(state, algorithm, output);

        // Main application menu
        int choice;

        do {

            System.out.println("\n========== BANKER'S ALGORITHM ==========");
            System.out.println("1. Request Resources");
            System.out.println("2. Display Current System State");
            System.out.println("0. Exit");
            System.out.println("========================================");

            choice = input.readMenuChoice();

            switch (choice) {

                case 1:

                    // Select process
                    int processId = input.readProcessId(
                            state.getProcessCount()
                    );

                    // Read requested resources
                    int[] request = input.readResourceRequest(
                            state.getResourceTypeCount()
                    );

                    // Process the request
                    ResourceRequestResult requestResult =
                            algorithm.requestResources(processId, request);

                    // Display request decision
                    output.displayRequestResult(requestResult);

                    // Display updated state and its current safety status
                    displayCurrentSystemState(state, algorithm, output);

                    break;

                case 2:

                    displayCurrentSystemState(state, algorithm, output);

                    break;

                case 0:

                    System.out.println("Exiting Banker's Algorithm...");

                    break;
            }

        } while (choice != 0);

        input.close();
    }

    private static void displayCurrentSystemState(
            SystemState state,
            BankersAlgorithm algorithm,
            OutputHandler output) {
        output.displaySystemState(state);

        SafetyResult safetyResult = algorithm.checkSafety();
        output.displaySafetyResult(safetyResult);
    }
}
