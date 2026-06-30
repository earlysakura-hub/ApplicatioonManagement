package coop;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class CoOpManager {
    private static ArrayList<Position> positions = new ArrayList<>();
    private static Scanner input = new Scanner(System.in);
    private static final String FILE_NAME = "positions.csv";

    public static void main(String[] args) {
        createCSVFile();
        loadPositionsFromCSV();

        int choice = 0;

        do {
            System.out.println();
            System.out.println("===== Co-op Job Application Management System =====");
            System.out.println("1. Add Position");
            System.out.println("2. Edit Position");
            System.out.println("3. Delete Position");
            System.out.println("4. Print All Positions");
            System.out.println("5. Filter Positions");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            try {
                choice = Integer.parseInt(input.nextLine());

                if (choice == 1) {
                    addPosition();
                } else if (choice == 2) {
                    editPosition();
                } else if (choice == 3) {
                    deletePosition();
                } else if (choice == 4) {
                    printAllPositions();
                } else if (choice == 5) {
                    filterPositions();
                } else if (choice == 6) {
                    System.out.println("Program ended.");
                } else {
                    System.out.println("Invalid option. Please choose 1, 2, 3, 4, 5, or 6.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }

        } while (choice != 6);

        input.close();
    }

    public static void addPosition() {
        System.out.println();
        System.out.println("=== Add Position ===");

        System.out.print("Enter job title: ");
        String jobTitle = input.nextLine();

        System.out.print("Enter company name: ");
        String companyName = input.nextLine();

        LocalDate applicationDate = getDateInput("Enter application date, for example 2026-06-12: ");

        boolean replied = askYesNo("Has the company replied?");
        boolean hired = askYesNo("Were you hired?");
        boolean followUpEmailSent = askYesNo("Did you send a follow-up email?");

        Position newPosition = new Position(
                jobTitle,
                companyName,
                applicationDate,
                replied,
                hired,
                followUpEmailSent
        );

        positions.add(newPosition);
        saveAllPositionsToCSV();

        System.out.println("Position added successfully.");
        System.out.println("The position has been saved to " + FILE_NAME);
    }

    public static void editPosition() {
        System.out.println();
        System.out.println("=== Edit Position ===");

        if (positions.isEmpty()) {
            System.out.println("No positions to edit.");
            return;
        }

        printAllPositions();

        int index = getIntInput("Enter the position number you want to edit: ") - 1;

        if (index < 0 || index >= positions.size()) {
            System.out.println("Invalid position number.");
            return;
        }

        Position position = positions.get(index);

        System.out.println();
        System.out.println("What do you want to edit?");
        System.out.println("1. Job Title");
        System.out.println("2. Company Name");
        System.out.println("3. Application Date");
        System.out.println("4. Replied");
        System.out.println("5. Hired");
        System.out.println("6. Follow-up Email Sent");
        System.out.println("7. Edit All Information");

        int choice = getIntInput("Choose an option: ");

        if (choice == 1) {
            System.out.print("Enter new job title: ");
            position.setJobTitle(input.nextLine());

        } else if (choice == 2) {
            System.out.print("Enter new company name: ");
            position.setCompanyName(input.nextLine());

        } else if (choice == 3) {
            LocalDate newDate = getDateInput("Enter new application date, for example 2026-06-12: ");
            position.setApplicationDate(newDate);

        } else if (choice == 4) {
            boolean replied = askYesNo("Has the company replied?");
            position.setReplied(replied);

        } else if (choice == 5) {
            boolean hired = askYesNo("Were you hired?");
            position.setHired(hired);

        } else if (choice == 6) {
            boolean followUpEmailSent = askYesNo("Did you send a follow-up email?");
            position.setFollowUpEmailSent(followUpEmailSent);

        } else if (choice == 7) {
            System.out.print("Enter new job title: ");
            position.setJobTitle(input.nextLine());

            System.out.print("Enter new company name: ");
            position.setCompanyName(input.nextLine());

            LocalDate newDate = getDateInput("Enter new application date, for example 2026-06-12: ");
            position.setApplicationDate(newDate);

            boolean replied = askYesNo("Has the company replied?");
            position.setReplied(replied);

            boolean hired = askYesNo("Were you hired?");
            position.setHired(hired);

            boolean followUpEmailSent = askYesNo("Did you send a follow-up email?");
            position.setFollowUpEmailSent(followUpEmailSent);

        } else {
            System.out.println("Invalid option.");
            return;
        }

        saveAllPositionsToCSV();

        System.out.println("Position updated successfully.");
        System.out.println("The CSV file has also been updated.");
    }

    public static void deletePosition() {
        System.out.println();
        System.out.println("=== Delete Position ===");

        if (positions.isEmpty()) {
            System.out.println("No positions to delete.");
            return;
        }

        printAllPositions();

        int index = getIntInput("Enter the position number you want to delete: ") - 1;

        if (index < 0 || index >= positions.size()) {
            System.out.println("Invalid position number.");
            return;
        }

        Position selectedPosition = positions.get(index);

        System.out.println();
        System.out.println("You are about to delete this position:");
        selectedPosition.displayPosition(index + 1);

        boolean confirm = askYesNo("Are you sure you want to delete this position?");

        if (confirm) {
            positions.remove(index);
            saveAllPositionsToCSV();

            System.out.println("Position deleted successfully.");
            System.out.println("The CSV file has also been updated.");
        } else {
            System.out.println("Delete cancelled.");
        }
    }

    public static void printAllPositions() {
        System.out.println();
        System.out.println("=== All Positions ===");

        if (positions.isEmpty()) {
            System.out.println("No positions have been added yet.");
            return;
        }

        for (int i = 0; i < positions.size(); i++) {
            positions.get(i).displayPosition(i + 1);
        }
    }

    public static void filterPositions() {
        System.out.println();
        System.out.println("=== Filter Positions ===");

        if (positions.isEmpty()) {
            System.out.println("No positions to filter.");
            return;
        }

        System.out.println("Filter by:");
        System.out.println("1. Job Title");
        System.out.println("2. Company Name");
        System.out.println("3. Application Date");
        System.out.println("4. Replied");
        System.out.println("5. Hired");
        System.out.println("6. Follow-up Email Sent");

        int choice = getIntInput("Choose an option: ");

        boolean found = false;

        if (choice == 1) {
            System.out.print("Enter job title keyword: ");
            String keyword = input.nextLine().toLowerCase();

            for (int i = 0; i < positions.size(); i++) {
                if (positions.get(i).getJobTitle().toLowerCase().contains(keyword)) {
                    positions.get(i).displayPosition(i + 1);
                    found = true;
                }
            }

        } else if (choice == 2) {
            System.out.print("Enter company name keyword: ");
            String keyword = input.nextLine().toLowerCase();

            for (int i = 0; i < positions.size(); i++) {
                if (positions.get(i).getCompanyName().toLowerCase().contains(keyword)) {
                    positions.get(i).displayPosition(i + 1);
                    found = true;
                }
            }

        } else if (choice == 3) {
            LocalDate date = getDateInput("Enter application date, for example 2026-06-12: ");

            for (int i = 0; i < positions.size(); i++) {
                if (positions.get(i).getApplicationDate().equals(date)) {
                    positions.get(i).displayPosition(i + 1);
                    found = true;
                }
            }

        } else if (choice == 4) {
            boolean replied = askYesNo("Filter positions that have replied?");

            for (int i = 0; i < positions.size(); i++) {
                if (positions.get(i).isReplied() == replied) {
                    positions.get(i).displayPosition(i + 1);
                    found = true;
                }
            }

        } else if (choice == 5) {
            boolean hired = askYesNo("Filter positions that hired you?");

            for (int i = 0; i < positions.size(); i++) {
                if (positions.get(i).isHired() == hired) {
                    positions.get(i).displayPosition(i + 1);
                    found = true;
                }
            }

        } else if (choice == 6) {
            boolean followUpEmailSent = askYesNo("Filter positions with follow-up email sent?");

            for (int i = 0; i < positions.size(); i++) {
                if (positions.get(i).isFollowUpEmailSent() == followUpEmailSent) {
                    positions.get(i).displayPosition(i + 1);
                    found = true;
                }
            }

        } else {
            System.out.println("Invalid option.");
            return;
        }

        if (!found) {
            System.out.println("No matching positions found.");
        }
    }

    public static boolean askYesNo(String question) {
        while (true) {
            System.out.print(question + " Enter yes/no: ");
            String answer = input.nextLine().trim().toLowerCase();

            if (answer.equals("yes")) {
                return true;
            } else if (answer.equals("no")) {
                return false;
            } else {
                System.out.println("Please enter yes or no.");
            }
        }
    }

    public static LocalDate getDateInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                return LocalDate.parse(input.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
    }

    public static int getIntInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public static void createCSVFile() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            try {
                FileWriter writer = new FileWriter(FILE_NAME);

                writer.write("Job Title,Company Name,Application Date,Replied,Hired,Follow-up Email Sent\n");

                writer.close();

                System.out.println(FILE_NAME + " created successfully.");
            } catch (IOException e) {
                System.out.println("An error occurred while creating the CSV file.");
            }
        }
    }

    public static void saveAllPositionsToCSV() {
        try {
            FileWriter writer = new FileWriter(FILE_NAME);

            writer.write("Job Title,Company Name,Application Date,Replied,Hired,Follow-up Email Sent\n");

            for (Position position : positions) {
                writer.write(position.toCSV() + "\n");
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("An error occurred while saving to the CSV file.");
        }
    }

    public static void loadPositionsFromCSV() {
        try {
            File file = new File(FILE_NAME);
            Scanner fileReader = new Scanner(file);

            if (fileReader.hasNextLine()) {
                fileReader.nextLine();
            }

            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",");

                if (data.length == 6) {
                    String jobTitle = data[0];
                    String companyName = data[1];
                    LocalDate applicationDate = LocalDate.parse(data[2]);
                    boolean replied = data[3].equalsIgnoreCase("Yes");
                    boolean hired = data[4].equalsIgnoreCase("Yes");
                    boolean followUpEmailSent = data[5].equalsIgnoreCase("Yes");

                    Position position = new Position(
                            jobTitle,
                            companyName,
                            applicationDate,
                            replied,
                            hired,
                            followUpEmailSent
                    );

                    positions.add(position);
                }
            }

            fileReader.close();

        } catch (Exception e) {
            System.out.println("Could not load existing positions.");
        }
    }
}