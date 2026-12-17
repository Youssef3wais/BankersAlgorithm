package model;

public class SystemState {
    private int processCount;
    private int resourceTypeCount; //ex: A B C -> 3 resources

    private int[][] allocation;
    private int[][] maximum;
    private int[][] need;

    private int[] available;

    public SystemState(int processCount, int resourceTypeCount, int[][] allocation, int[][] maximum, int[] available) {

        this.processCount = processCount;
        this.resourceTypeCount = resourceTypeCount;

        this.allocation = allocation;
        this.maximum = maximum;
        this.available = available;

        calculateNeed();
    }

    public void calculateNeed() {
        //need = max - allocation
        need = new int[processCount][resourceTypeCount];

        for (int i = 0; i < processCount; i++) {
            for (int j = 0; j < resourceTypeCount; j++) {

                need[i][j] = maximum[i][j] - allocation[i][j];

            }
        }
    }


    //for the Resource-Request Checking.
    public SystemState copy() {

        int[][] allocationCopy = new int[processCount][resourceTypeCount];
        int[][] maximumCopy = new int[processCount][resourceTypeCount];
        int[] availableCopy = new int[resourceTypeCount];

        for (int i = 0; i < processCount; i++) {
            for (int j = 0; j < resourceTypeCount; j++) {

                allocationCopy[i][j] = allocation[i][j];
                maximumCopy[i][j] = maximum[i][j];

            }
        }

        for (int j = 0; j < resourceTypeCount; j++) {
            availableCopy[j] = available[j];
        }

        return new SystemState(
                processCount,
                resourceTypeCount,
                allocationCopy,
                maximumCopy,
                availableCopy
        );
    }

    public int getProcessCount() {
        return processCount;
    }

    public int getResourceTypeCount() {
        return resourceTypeCount;
    }

    public int[][] getAllocation() {
        return allocation;
    }

    public int[][] getMaximum() {
        return maximum;
    }

    public int[][] getNeed() {
        return need;
    }

    public int[] getAvailable() {
        return available;
    }
}
