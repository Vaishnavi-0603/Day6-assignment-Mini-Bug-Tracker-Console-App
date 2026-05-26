package main;

import dao.BugDAO;
import exceptions.EmptyTitleException;
import exceptions.InvalidSeverityException;
import models.Bug;
import models.Task;
import services.IssueService;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final IssueService service = new IssueService();
    private static final BugDAO bugDAO = new BugDAO();
    private static int idCounter = 1;

    public static void main(String[] args) {
        int choice = 0;
        while (choice != 6) {
            System.out.println("\n===== Bug Tracker Menu =====");
            System.out.println("1. Add Bug");
            System.out.println("2. Add Task");
            System.out.println("3. View All Issues");
            System.out.println("4. Update Bug Status");
            System.out.println("5. Delete Bug");
            System.out.println("6. Exit");
            System.out.print("Choice: ");
            String line = sc.nextLine().trim();
            try {
                choice = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
                continue;
            }

            try {
                switch (choice) {
                    case 1 -> addBug();
                    case 2 -> addTask();
                    case 3 -> service.displayAllIssues();
                    case 4 -> updateStatus();
                    case 5 -> deleteBug();
                    case 6 -> System.out.println("Goodbye!");
                    default -> System.out.println("Invalid option.");
                }
            } catch (EmptyTitleException | InvalidSeverityException e) {
                System.out.println("Validation Error: " + e.getMessage());
                logError(e);
            } catch (SQLException e) {
                System.out.println("DB Error: " + e.getMessage());
                logError(e);
            }
        }
    }

    private static void addBug() throws EmptyTitleException, InvalidSeverityException, SQLException {
        System.out.print("Title: ");
        String title = sc.nextLine();
        System.out.print("Assigned To: ");
        String assignedTo = sc.nextLine();
        System.out.print("Severity (Low/Medium/High): ");
        String severity = sc.nextLine();
        Bug bug = new Bug(idCounter++, title, assignedTo, severity, "OPEN");
        service.addIssue(bug);
        bugDAO.insertBug(bug);
    }

    private static void addTask() throws EmptyTitleException, InvalidSeverityException {
        System.out.print("Title: ");
        String title = sc.nextLine();
        System.out.print("Assigned To: ");
        String assignedTo = sc.nextLine();
        System.out.print("Estimated Hours: ");
        String hoursLine = sc.nextLine().trim();
        int hours = hoursLine.isEmpty() ? 0 : Integer.parseInt(hoursLine);
        service.addIssue(new Task(idCounter++, title, assignedTo, hours));
    }

    private static void updateStatus() throws SQLException {
        System.out.print("Bug ID: ");
        String idLine = sc.nextLine().trim();
        int id = Integer.parseInt(idLine);
        System.out.print("New Status (OPEN/IN_PROGRESS/CLOSED): ");
        String status = sc.nextLine();
        bugDAO.updateStatus(id, status);
    }

    private static void deleteBug() throws SQLException {
        System.out.print("Bug ID: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        bugDAO.deleteBug(id);
    }

    private static void logError(Exception e) {
        try (FileWriter fw = new FileWriter("error.log", true)) {
            fw.write(java.time.LocalDateTime.now() + " - " + e.getClass().getSimpleName() + ": " + e.getMessage() + "\n");
        } catch (IOException ex) {
            System.out.println("Failed to write to error.log");
        }
    }
}
