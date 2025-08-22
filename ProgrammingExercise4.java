/*
Isaiah Clark
06/29/2025
Programming Exercise 4
COP2551C Intro to Java OOP
Description:
This program is designed to allow users
to input and store their social and 
salary information and allow them to look up
what information has been stored throughout
*/

import java.util.Scanner;

class Employee {
    private String ssn;
    private String firstName;
    private String lastName;
    private double annualSalary;

    // Constructor
    public Employee(String ssn, String firstName, String lastName, double annualSalary) {
        if (!isValidSSN(ssn) || !isValidName(firstName) || !isValidName(lastName) || !isValidSalary(annualSalary)) {
            throw new IllegalArgumentException("Invalid employee data.");
        }
        this.ssn = ssn;
        this.firstName = firstName;
        this.lastName = lastName;
        this.annualSalary = annualSalary;
    }

    // Input method
    public static Employee inputEmployee(Scanner scanner) {
        System.out.print("Enter SSN (9 digits): ");
        String ssn = scanner.nextLine();

        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter annual salary (e.g., 50000.00): ");
        double salary;
        try {
            salary = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            salary = -1;
        }

        return new Employee(ssn, firstName, lastName, salary);
    }

    // Output method
    public void displayEmployee() {
        System.out.printf("SSN: %s | Name: %s %s | Annual Salary: $%.2f\n", ssn, firstName, lastName, annualSalary);
    }

    // Validation methods
    private boolean isValidSSN(String ssn) {
        return ssn.matches("\\d{9}");
    }

    private boolean isValidName(String name) {
        return name.matches("[A-Za-z]{1,15}");
    }

    private boolean isValidSalary(double salary) {
        return salary >= 0;
    }

    public String getSSN() {
        return ssn;
    }

    public double getAnnualSalary() {
        return annualSalary;
    }
}

public class ProgrammingExercise4 {
    private static Employee[] employees = new Employee[100];
    private static int count = 0;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            displayMenu();
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> createEmployee();
                case 2 -> searchEmployee();
                case 3 -> displayAllEmployees();
                case 4 -> System.out.println("Exiting program.");
                default -> System.out.println("Invalid option.");
            }//end of switch
            
        }//end of do 
        while (choice != 4);
    }//end of main

    // Display menu
    private static void displayMenu() {
        System.out.println("\nMenu:");
        System.out.println("1 - Create an employee");
        System.out.println("2 - Search for an employee by SSN");
        System.out.println("3 - Display all employees");
        System.out.println("4 - Quit program");
        System.out.print("Enter your choice: ");
    }//end of displayMenu

    // Create a new employee
    private static void createEmployee() {
        try {
            Employee emp = Employee.inputEmployee(scanner);
            if (count < employees.length) {
                employees[count++] = emp;
                System.out.println("Employee added successfully.");
            }//end of if
             
            else {
                System.out.println("Employee list is full.");
            }//end of else
            
        }//end of try
        
         catch (IllegalArgumentException e) {
            System.out.println("Failed to add employee: " + e.getMessage());
        }//end of catch
        
    }//end of createEmployee

    // Search for an employee by SSN
    private static void searchEmployee() {
        System.out.print("Enter SSN to search: ");
        String ssn = scanner.nextLine();
        for (int i = 0; i < count; i++) {
            if (employees[i].getSSN().equals(ssn)) {
                employees[i].displayEmployee();
                return;
            }
        }//end of for
        System.out.println("Employee not found.");
    }//end of searchEployee

    // Display all employees
    private static void displayAllEmployees() {
        if (count == 0) {
            System.out.println("No employees to display.");
            return;
        }//end of displayAllEmployees

        double totalSalary = 0;
        System.out.println("\nAll Employees:");
        for (int i = 0; i < count; i++) {
            employees[i].displayEmployee();
            totalSalary += employees[i].getAnnualSalary();
        }//end of for
        System.out.printf("Total Salary for All Employees: $%.2f\n", totalSalary);
    }//end of display all employees
}//end of ProgrammingExercise4
