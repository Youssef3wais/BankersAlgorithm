package input;

import java.util.Scanner;

import model.SystemState;

public class InputHandler {

    private final Scanner scanner;

    public InputHandler() {
        scanner = new Scanner(System.in);
    }

    public int readPositiveInt(String message) {
        while (true) {
            int value = readInt(message);

            if (value > 0) {
                return value;
            }

            System.out.println("Please enter a positive integer.");
        }
    }

    private int readNonNegativeInt(String message) {
        while (true) {
            int value = readInt(message);

            if (value >= 0) {
                return value;
            }

            System.out.println("Please enter a non-negative integer.");
        }
    }

    private int readInt(String message) {
        while (true) {
            String input = readLine(message);

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private String readLine(String message) {
        System.out.print(message);

        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("Input ended unexpectedly.");
        }

        return scanner.nextLine().trim();
    }

    private int[] readNonNegativeRow(String message, int valueCount) {
        while (true) {
            String input = readLine(message);
            String[] values = input.isEmpty() ? new String[0] : input.split("\\s+");

            if (values.length != valueCount) {
                System.out.println(
                        "Enter exactly " + valueCount
                                + " non-negative integers separated by spaces."
                );
                continue;
            }

            int[] row = new int[valueCount];
            boolean valid = true;

            for (int i = 0; i < valueCount; i++) {
                try {
                    row[i] = Integer.parseInt(values[i]);
                } catch (NumberFormatException exception) {
                    valid = false;
                    break;
                }

                if (row[i] < 0) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                return row;
            }

            System.out.println(
                    "Enter exactly " + valueCount
                            + " non-negative integers separated by spaces."
            );
        }
    }

    public SystemState readSystemState() {
        System.out.println("\n========== INITIAL SYSTEM DATA ==========");
        System.out.println("1. Use the saved example matrices");
        System.out.println("2. Enter all system data manually");
        System.out.println("=========================================");

        int dataChoice;
        do {
            dataChoice = readInt("Choose an option: ");
            if (dataChoice != 1 && dataChoice != 2) {
                System.out.println("Invalid choice. Enter 1 or 2.");
            }
        } while (dataChoice != 1 && dataChoice != 2);

        if (dataChoice == 1) {
            return readSavedSystemState();
        }

        int processCount = readPositiveInt("Enter number of processes: ");
        int resourceTypeCount = readPositiveInt("Enter number of resource types: ");

        int[][] allocation = new int[processCount][resourceTypeCount];
        int[][] maximum = new int[processCount][resourceTypeCount];
        int[] available = new int[resourceTypeCount];

        System.out.println(
                "\nEnter Allocation Matrix (one row per process, values separated by spaces):"
        );

        for (int i = 0; i < processCount; i++) {
            allocation[i] = readNonNegativeRow(
                    "P" + i + " (" + resourceTypeCount + " values): ",
                    resourceTypeCount
            );
        }

        System.out.println(
                "\nEnter Maximum Matrix (one row per process, values separated by spaces):"
        );

        for (int i = 0; i < processCount; i++) {
            while (true) {
                int[] row = readNonNegativeRow(
                        "P" + i + " (" + resourceTypeCount + " values): ",
                        resourceTypeCount
                );
                boolean valid = true;

                for (int j = 0; j < resourceTypeCount; j++) {
                    if (row[j] < allocation[i][j]) {
                        valid = false;
                        break;
                    }
                }

                if (valid) {
                    maximum[i] = row;
                    break;
                }

                System.out.println(
                        "Maximum cannot be less than Allocation. Please re-enter the row."
                );
            }
        }

        System.out.println("\nEnter Available Resources:");
        available = readNonNegativeRow(
                "Available (" + resourceTypeCount + " values): ",
                resourceTypeCount
        );

        return new SystemState(
                processCount,
                resourceTypeCount,
                allocation,
                maximum,
                available
        );
    }

    private SystemState readSavedSystemState() {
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

        System.out.println("\nUsing the saved example matrices (5 processes, 3 resource types).");
        System.out.println("Enter Available Resources:");
        int[] available = readNonNegativeRow(
                "Available (3 values): ",
                3
        );

        return new SystemState(5, 3, allocation, maximum, available);
    }

    public int readProcessId(int processCount) {
        while (true) {
            int processId = readNonNegativeInt(
                    "Enter process ID (0 - " + (processCount - 1) + "): "
            );

            if (processId < processCount) {
                return processId;
            }

            System.out.println("Invalid process ID. Try again.");
        }
    }

    public int[] readResourceRequest(int resourceTypeCount) {
        System.out.println(
                "\nEnter requested resources (values separated by spaces):"
        );
        return readNonNegativeRow(
                "Request (" + resourceTypeCount + " values): ",
                resourceTypeCount
        );
    }

    public void close() {
        scanner.close();
    }

    public int readMenuChoice() {
        while (true) {
            int choice = readInt("Choose an option: ");

            if (choice >= 0 && choice <= 2) {
                return choice;
            }

            System.out.println("Invalid choice. Enter 0, 1, or 2.");
        }
    }
}
