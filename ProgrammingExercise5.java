/*
Isaiah Clark
Programming Exercise 5
7/13/2025
COP2551C Intro to OOP Java
Description:
This program is designed to allow users
to input a role for part time employees as well as 
full time emplyees into the system and view the
employees with the information as the have added them
*/
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
class Employee {
    protected String ssn;
    protected String firstName;
    protected String lastName;

    public Employee() {}

    public Employee(String ssn, String firstName, String lastName) {
        if (!isValidSSN(ssn) || !isValidName(firstName) || !isValidName(lastName)) {
            throw new IllegalArgumentException("Invalid employee data.");
        }//end if
        
        this.ssn = ssn;
        this.firstName = firstName;
        this.lastName = lastName;
    }//end Employee

    public void input(Scanner scanner) {
        System.out.print("Enter SSN (9 digits): ");
        ssn = scanner.nextLine();

        System.out.print("Enter first name: ");
        firstName = scanner.nextLine();

        System.out.print("Enter last name: ");
        lastName = scanner.nextLine();
    }//end input

    public void output() {
        System.out.printf("SSN: %s | Name: %s %s", ssn, firstName, lastName);
    }//end output

    public String getSSN() {
        return ssn;
    }//end getSSN

    protected boolean isValidSSN(String ssn) {
        return ssn != null && ssn.matches("\\d{9}");
    }//end isValidSSN

    protected boolean isValidName(String name) {
        return name != null && name.matches("[A-Za-z]{1,15}");
    }//end isValidName
    
}//end Employee

// Full-time employee class
class FullTimeEmployee extends Employee implements Comparable<FullTimeEmployee> {
    private double annualSalary;

    public FullTimeEmployee() {}

    public FullTimeEmployee(String ssn, String firstName, String lastName, double salary) {
        super(ssn, firstName, lastName);
        if (!isValidSalary(salary)) throw new IllegalArgumentException("Invalid salary.");
        this.annualSalary = salary;
    }//end FullTimeEmployee

    @Override
    public void input(Scanner scanner) {
        super.input(scanner);
        System.out.print("Enter annual salary: ");
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid. Enter numeric salary: ");
            scanner.next();
        }//end while
        
        annualSalary = scanner.nextDouble();
        scanner.nextLine(); // consume newline
    }//end input

    @Override
    public void output() {
        super.output();
        System.out.printf(" | Annual Salary: $%.2f\n", annualSalary);
    }//end output

    public double getAnnualSalary() {
        return annualSalary;
    }//end getAnnualSalary

    private boolean isValidSalary(double salary) {
        return salary >= 0;
    }//end isValidSalary

    @Override
    public int compareTo(FullTimeEmployee o) {
        return this.ssn.compareTo(o.ssn);
    }//end compareTo
    
}//end FullTimeEmployee

// Part-time employee class
class PartTimeEmployee extends Employee implements Comparable<PartTimeEmployee> {
    private double hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee() {}

    public PartTimeEmployee(String ssn, String firstName, String lastName, double hours, double rate) {
        super(ssn, firstName, lastName);
        if (!isValid(hours, rate)) throw new IllegalArgumentException("Invalid hours or rate.");
        this.hoursWorked = hours;
        this.hourlyRate = rate;
    }//end PartTimeEmployee

    @Override
    public void input(Scanner scanner) {
        super.input(scanner);
        System.out.print("Enter hours worked: ");
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid. Enter numeric hours: ");
            scanner.next();
        }//end while
        
        hoursWorked = scanner.nextDouble();

        System.out.print("Enter hourly rate: ");
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid. Enter numeric rate: ");
            scanner.next();
        }//end while
        
        hourlyRate = scanner.nextDouble();
        scanner.nextLine(); // consume newline
    }//end input

    @Override
    public void output() {
        super.output();
        System.out.printf(" | Hours Worked: %.2f | Hourly Rate: $%.2f | Weekly Pay: $%.2f\n",
                hoursWorked, hourlyRate, getWeeklyPay());
    }//end output

    public double getWeeklyPay() {
        return hoursWorked * hourlyRate;
    }//end getWeeklyPay

    private boolean isValid(double hours, double rate) {
        return hours >= 0 && rate >= 0;
    }//end isValid

    @Override
    public int compareTo(PartTimeEmployee o) {
        return this.ssn.compareTo(o.ssn);
    }//end compareTo
}

// Main class
public class ProgrammingExercise5 {
    private static ArrayList<FullTimeEmployee> FT = new ArrayList<>();
    private static ArrayList<PartTimeEmployee> PT = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;
        while (!exit) {
            mainMenu();
            String choice = scanner.nextLine();
            switch (choice) {
                case "1" -> fullTimeMenu();
                case "2" -> partTimeMenu();
                case "3" -> {
                    System.out.println("Exiting...");
                    exit = true;
                }//end case"3"
                
                default -> System.out.println("Invalid choice.");
            }//end switch
            
        }//end while
        
    }//end main

    private static void mainMenu() {
        System.out.println("\nMain Menu");
        System.out.println("1 - Full-Time Employees");
        System.out.println("2 - Part-Time Employees");
        System.out.println("3 - Quit");
        System.out.print("Enter your choice: ");
    }//end mainMenu

    private static void fullTimeMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\nFull-Time Menu");
            System.out.println("1 - Create FT Employee");
            System.out.println("2 - Search FT Employee");
            System.out.println("3 - Display All FT Employees");
            System.out.println("4 - Back to Main Menu");
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> {
                    FullTimeEmployee emp = new FullTimeEmployee();
                    emp.input(scanner);
                    FT.add(emp);
                    System.out.println("Full-time employee added.");
                }//end case"1"
                
                case "2" -> {
                    System.out.print("Enter SSN to search: ");
                    String ssn = scanner.nextLine();
                    searchFT(ssn);
                }//end case"2"
                
                case "3" -> displayAllFT();
                case "4" -> back = true;
                default -> System.out.println("Invalid option.");
            }//end switch
            
        }//end while
        
    }//end fullTimeMenu

    private static void partTimeMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\nPart-Time Menu");
            System.out.println("1 - Create PT Employee");
            System.out.println("2 - Generate Payroll");
            System.out.println("3 - Search PT Employee");
            System.out.println("4 - Display All PT Employees");
            System.out.println("5 - Back to Main Menu");
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> {
                    PartTimeEmployee emp = new PartTimeEmployee();
                    emp.input(scanner);
                    PT.add(emp);
                    System.out.println("Part-time employee added.");
                }//end case "1"
                
                case "2" -> generatePayroll();
                case "3" -> {
                    System.out.print("Enter SSN to search: ");
                    String ssn = scanner.nextLine();
                    searchPT(ssn);
                }//end case "3"
                
                case "4" -> displayAllPT();
                case "5" -> back = true;
                default -> System.out.println("Invalid option.");
            }//end switch
            
        }//end while
        
    }//end partTimeMenu

    private static void searchFT(String ssn) {
        Collections.sort(FT);
        int index = Collections.binarySearch(FT, new FullTimeEmployee(ssn, "", "", 0));
        if (index >= 0) {
            FT.get(index).output();
        }//end if
        
         else {
            System.out.println("Full-time employee not found.");
        }//emd else
        
    }//end searchFT

    private static void searchPT(String ssn) {
        Collections.sort(PT);
        int index = Collections.binarySearch(PT, new PartTimeEmployee(ssn, "", "", 0, 0));
        if (index >= 0) {
            PT.get(index).output();
        }//end if 
        
        else {
            System.out.println("Part-time employee not found.");
        }//end else
        
    }//end searchPT

    private static void displayAllFT() {
        if (FT.isEmpty()) {
            System.out.println("No full-time employees.");
            return;
        }//end if
        
        Collections.sort(FT);
        for (FullTimeEmployee emp : FT) {
            emp.output();
        }//end for
        
    }//end displayAllFT

    private static void displayAllPT() {
        if (PT.isEmpty()) {
            System.out.println("No part-time employees.");
            return;
        }//end if
        
        Collections.sort(PT);
        for (PartTimeEmployee emp : PT) {
            emp.output();
        }//end for
        
    }//end displayAllPT

    private static void generatePayroll() {
        if (PT.isEmpty()) {
            System.out.println("No part-time employees.");
            return;
        }//end if
        
        double totalPayroll = 0;
        for (PartTimeEmployee emp : PT) {
            emp.output();
            totalPayroll += emp.getWeeklyPay();
        }//end for
        
        System.out.printf("Total Payroll for Part-Time Employees: $%.2f\n", totalPayroll);
    }//end generatePayroll
    
}//end ProgrammingExercise5
