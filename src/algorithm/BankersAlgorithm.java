package algorithm;

import java.util.ArrayList;
import java.util.List;

import model.SystemState;
import model.ResourceRequestResult;
import model.SafetyResult;

public class BankersAlgorithm {

    private SystemState systemState;

    public BankersAlgorithm(SystemState systemState) {
        this.systemState = systemState;
    }

    public SafetyResult checkSafety() {

        int processCount = systemState.getProcessCount();
        int resourceTypeCount = systemState.getResourceTypeCount();

        int[] work = new int[resourceTypeCount];
        boolean[] finish = new boolean[processCount];

        int[][] allocation = systemState.getAllocation();
        int[][] need = systemState.getNeed();
        int[] available = systemState.getAvailable();

        List<Integer> safeSequence = new ArrayList<>();

        // Initialize Work = Available
        for (int j = 0; j < resourceTypeCount; j++) {
            work[j] = available[j];
        }

        // Initialize Finish = false
        for (int i = 0; i < processCount; i++) {
            finish[i] = false;
        }

        // Find processes that can finish
        boolean found;

        do {

            found = false;

            for (int i = 0; i < processCount; i++) {

                //if this processed alredy finished skip it
                if (finish[i]) {
                    continue;
                }

                // Check if Need[i] <= Work
                boolean canFinish = true;

                for (int j = 0; j < resourceTypeCount; j++) {

                    if (need[i][j] > work[j]) {
                        canFinish = false;
                        break;
                    }
                }

                if (canFinish) {
                    // if finished add its allocation -> work = work + allocation
                    for (int j = 0; j < resourceTypeCount; j++) {
                        work[j] += allocation[i][j];
                    }

                    finish[i] = true;
                    safeSequence.add(i);

                    found = true;
                }
            }

        } while (found);

        // Check whether all processes can finish
        boolean safe = safeSequence.size() == processCount;

        return new SafetyResult(safe, safeSequence);
    }



    public ResourceRequestResult requestResources(int processId, int[] request) {
        int processCount = systemState.getProcessCount();
        int resourceTypeCount = systemState.getResourceTypeCount();

        // Check process ID
        if (processId < 0 || processId >= processCount) {
            return new ResourceRequestResult( false, "Invalid process ID.", null);
        }

        // Check request dimensions
        if (request == null || request.length != resourceTypeCount) {
            return new ResourceRequestResult(false, "Invalid request 'resources differ' .", null);
        }

        int[][] need = systemState.getNeed();
        int[] available = systemState.getAvailable();

        // stp 1: Check request <= Need
        for (int j = 0; j < resourceTypeCount; j++) {

            if (request[j] < 0) {
                return new ResourceRequestResult(
                        false, "Request cannot contain negative resources.", null
                );
            }

            if (request[j] > need[processId][j]) {
                return new ResourceRequestResult(
                        false, "Request exceeds the process's remaining Need.", null
                );
            }
        }

        // stp 2: Check request <= available
        for (int j = 0; j < resourceTypeCount; j++) {

            if (request[j] > available[j]) {
                return new ResourceRequestResult(false, "Insufficient available resources.", null);
            }
        }

        // Create temporary system state
        SystemState temporaryState = systemState.copy();

        int[][] allocation = temporaryState.getAllocation();
        int[][] temporaryNeed = temporaryState.getNeed();
        int[] temporaryAvailable = temporaryState.getAvailable();

        // Temporarily allocate resources
        // stp 3: 
        for (int j = 0; j < resourceTypeCount; j++) {

            temporaryAvailable[j] -= request[j];
            allocation[processId][j] += request[j];
            temporaryNeed[processId][j] -= request[j];

        }

        // stp 4: Check safety of the temporary state
        BankersAlgorithm temporaryAlgorithm = new BankersAlgorithm(temporaryState);

        SafetyResult safetyResult = temporaryAlgorithm.checkSafety();

        if (safetyResult.isSafe()) {

            // if safe -> add it 
            int[][] originalAllocation = systemState.getAllocation();
            int[][] originalNeed = systemState.getNeed();
            int[] originalAvailable = systemState.getAvailable();

            for (int i = 0; i < processCount; i++) {
                for (int j = 0; j < resourceTypeCount; j++) {

                    originalAllocation[i][j] = allocation[i][j];
                    originalNeed[i][j] = temporaryNeed[i][j];

                }
            }

            for (int j = 0; j < resourceTypeCount; j++) {
                originalAvailable[j] = temporaryAvailable[j];
            }

            return new ResourceRequestResult(true, "Request granted. System remains safe.", safetyResult);
        }

        // Temporary state is discarded automatically
        return new ResourceRequestResult(false, "Request denied. Resulting state is unsafe.", safetyResult);
    }

}
