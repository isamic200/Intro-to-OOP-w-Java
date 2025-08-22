/*
Isaiah Clark
Programming Exercise 6
8/1/2025
COP2551C Intro to OOP Java
Description:
This program is a modification to the previous program
removing the Comparable class replacing this with the
Consultant class instead containing a contract 
amount and contract period in days
*/
import java.io.*;
import java.util.*;
import java.util.regex.*;

// Base class
class Employee implements Serializable {
    protected String ssn, firstName, lastName;
    public Employee() {}
    public Employee(String ssn, String fn, String ln) {
        if (!isValidSSN(ssn) || !isValidName(fn) || !isValidName(ln))
            throw new IllegalArgumentException("Invalid employee data");
        this.ssn = ssn;
        this.firstName = fn;
        this.lastName = ln;
    }//end Employee(Sring ssn, String fn, String ln)
    
    public void input(Scanner sc) {
        do {
            System.out.print("SSN (9 digits): ");
            ssn = sc.nextLine().trim();
        } while (!isValidSSN(ssn));
        do {
            System.out.print("First name (1–15 letters): ");
            firstName = sc.nextLine().trim();
        } while (!isValidName(firstName));
        do {
            System.out.print("Last name (1–15 letters): ");
            lastName = sc.nextLine().trim();
        } while (!isValidName(lastName));
    }//end input(Scanner sc)
    
    public void output() {
        System.out.printf("SSN: %s | Name: %s %s", ssn, firstName, lastName);
    }//end output
    
    protected boolean isValidSSN(String s) {
        return s != null && s.matches("\\d{9}");
    }//end isValidSSN(String s)
    
    protected boolean isValidName(String s) {
        return s != null && s.matches("[A-Za-z]{1,15}");
    }//end isValidName(String s)
    
    public String getSSN() { return ssn; }
}//end Employee implements Serializable

// Full-time employee
class FullTimeEmployee extends Employee implements Serializable {
    private double annualSalary;
    public FullTimeEmployee() {}
    public FullTimeEmployee(String ssn, String fn, String ln, double sal) {
        super(ssn, fn, ln);
        if (sal < 0) throw new IllegalArgumentException("Invalid salary");
        this.annualSalary = sal;
    }//end FullTimeEmployee(String ssn, String fn, String ln, double sal)
    
    public void input(Scanner sc) {
        super.input(sc);
        do {
            System.out.print("Annual salary (>=0): ");
            while (!sc.hasNextDouble()) {
                sc.nextLine();
                System.out.print("Invalid. Enter numeric salary: ");
            }
            annualSalary = sc.nextDouble();
            sc.nextLine();
        } while (annualSalary < 0);
    }//end input(Scanner sc)
    
    public void output() {
        super.output();
        System.out.printf(" | Annual Salary: $%.2f\n", annualSalary);
    }//end output
    
    public double getAnnualSalary() { return annualSalary; }
}//end FullTimeEmployee extends Employee implements Serializable

// Part-time employee
class PartTimeEmployee extends Employee implements Serializable {
    private double hoursWorked, hourlyRate;
    public PartTimeEmployee() {}
    public PartTimeEmployee(String ssn, String fn, String ln, double h, double r) {
        super(ssn, fn, ln);
        if (h < 0 || r < 0) throw new IllegalArgumentException("Invalid hours or rate");
        hoursWorked = h;
        hourlyRate = r;
    }//end PartTimeEmployee(String ssn, String fn, String ln, double h, double r)
    
    public void input(Scanner sc) {
        super.input(sc);
        do {
            System.out.print("Hours worked (>=0): ");
            while (!sc.hasNextDouble()) {
                sc.nextLine();
                System.out.print("Invalid. Numeric only: ");
            }
            hoursWorked = sc.nextDouble();
            sc.nextLine();
        } while (hoursWorked < 0);
        do {
            System.out.print("Hourly rate (>=0): ");
            while (!sc.hasNextDouble()) {
                sc.nextLine();
                System.out.print("Invalid. Numeric only: ");
            }
            hourlyRate = sc.nextDouble();
            sc.nextLine();
        } while (hourlyRate < 0);
    }//end input(Scanner sc)
    
    public void output() {
        super.output();
        System.out.printf(" | Hours: %.2f | Rate: $%.2f | Weekly Pay: $%.2f\n",
                hoursWorked, hourlyRate, getWeeklyPay());
    }//end output
    
    public double getWeeklyPay() { return hoursWorked * hourlyRate; }
}//end PartTimeEmployee extends Employee implements Serializable

// Consultant class
class Consultant extends Employee implements Serializable {
    private double contractAmount;
    private int contractPeriod;

    public Consultant() {}
    public Consultant(String ssn, String fn, String ln, double amount, int days) {
        super(ssn, fn, ln);
        setContractAmount(amount);
        setContractPeriod(days);
    }//end Consultant(String ssn, String fn, String ln, double amount, int days)

    public void input(Scanner sc) {
        super.input(sc);
        do {
            System.out.print("Contract amount (e.g. 1200.00): ");
            String s = sc.nextLine().trim();
            if (s.matches("\\d+\\.\\d{2}")) {
                contractAmount = Double.parseDouble(s);
                break;
            }
        } while (true);

        do {
            System.out.print("Contract period (days, integer >0): ");
            String s = sc.nextLine().trim();
            try {
                int d = Integer.parseInt(s);
                if (d > 0) {
                    contractPeriod = d;
                    break;
                }
            } catch (NumberFormatException ignored) {}
        } while (true);
    }//end input(Scanner sc)

    public void output() {
        super.output();
        System.out.printf(" | Contract: $%.2f over %d days\n", contractAmount, contractPeriod);
    }//end output

    public void setContractAmount(double d) {
        if (d < 0 || Math.round(d * 100) != d * 100)
            throw new IllegalArgumentException("Invalid contract amount");
        contractAmount = d;
    }//end setContractAmount(double d)
    public void setContractPeriod(int d) {
        if (d <= 0) throw new IllegalArgumentException("Invalid contract period");
        contractPeriod = d;
    }//end setContractPeriod(int d)
    
}//end Consultant extends Employee implements Serializable

// Main program class
public class ProgrammingExercise6 {
    private static final String FILE_FT = "fulltime.dat";
    private static final String FILE_PT = "parttime.dat";
    private static final String FILE_CON = "consultant.dat";

    private static ArrayList<FullTimeEmployee> ftList = loadList(FILE_FT);
    private static ArrayList<PartTimeEmployee> ptList = loadList(FILE_PT);
    private static ArrayList<Consultant> ciList = loadList(FILE_CON);

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Program will load existing data files (if any),\n"
                + "and save updated lists upon exit.\n"
                + "Files in use:\n"
                + " - " + FILE_FT + "\n"
                + " - " + FILE_PT + "\n"
                + " - " + FILE_CON + "\n");

        boolean exit = false;
        while (!exit) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Full-Time Employees");
            System.out.println("2. Part-Time Employees");
            System.out.println("3. Consultants");
            System.out.println("4. Quit");
            System.out.print("Choice: ");
            String c = sc.nextLine().trim();
            switch (c) {
                case "1" -> menuFT();
                case "2" -> menuPT();
                case "3" -> menuCI();
                case "4" -> exit = true;
                default -> System.out.println("Invalid.");
            }
        }

        saveList(ftList, FILE_FT);
        saveList(ptList, FILE_PT);
        saveList(ciList, FILE_CON);
        System.out.println("All data saved. Goodbye!");
    }//end main

    // Full-Time menu
    private static void menuFT() {
        while (true) {
            System.out.println("\nFull-Time Menu:");
            System.out.println("1. Add");
            System.out.println("2. Search by SSN");
            System.out.println("3. Display All");
            System.out.println("4. Back");
            System.out.print("Choice: ");
            String c = sc.nextLine().trim();
            switch (c) {
                case "1" -> {
                    FullTimeEmployee e = new FullTimeEmployee();
                    e.input(sc);
                    ftList.add(e);
                    System.out.println("Added.");
                }
                case "2" -> {
                    System.out.print("SSN: ");
                    String s = sc.nextLine().trim();
                    for (var e : ftList) {
                        if (e.getSSN().equals(s)) {
                            e.output();
                            break;
                        }
                    }
                }
                case "3" -> {
                    for (var e : ftList) e.output();
                }
                case "4" -> { return; }
                default -> System.out.println("Invalid.");
            }
        }
    }//end menuFT

    // Part-Time menu
    private static void menuPT() {
        while (true) {
            System.out.println("\nPart-Time Menu:");
            System.out.println("1. Add");
            System.out.println("2. Search by SSN");
            System.out.println("3. Display All");
            System.out.println("4. Back");
            System.out.print("Choice: ");
            String c = sc.nextLine().trim();
            switch (c) {
                case "1" -> {
                    PartTimeEmployee e = new PartTimeEmployee();
                    e.input(sc);
                    ptList.add(e);
                    System.out.println("Added.");
                }
                case "2" -> {
                    System.out.print("SSN: ");
                    String s = sc.nextLine().trim();
                    for (var e : ptList) {
                        if (e.getSSN().equals(s)) {
                            e.output();
                            break;
                        }
                    }
                }
                case "3" -> {
                    for (var e : ptList) e.output();
                }
                case "4" -> { return; }
                default -> System.out.println("Invalid.");
            }
        }
    }//end menuPT

    // Consultant menu
    private static void menuCI() {
        while (true) {
            System.out.println("\nConsultant Menu:");
            System.out.println("1. Add");
            System.out.println("2. Search by SSN");
            System.out.println("3. Display All");
            System.out.println("4. Back");
            System.out.print("Choice: ");
            String c = sc.nextLine().trim();
            switch (c) {
                case "1" -> {
                    Consultant e = new Consultant();
                    e.input(sc);
                    ciList.add(e);
                    System.out.println("Added.");
                }
                case "2" -> {
                    System.out.print("SSN: ");
                    String s = sc.nextLine().trim();
                    for (var e : ciList) {
                        if (e.getSSN().equals(s)) {
                            e.output();
                            break;
                        }
                    }
                }
                case "3" -> {
                    for (var e : ciList) e.output();
                }
                case "4" -> { return; }
                default -> System.out.println("Invalid.");
            }
        }
    }//end menu CI

    @SuppressWarnings("unchecked")
    private static <T> ArrayList<T> loadList(String fn) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fn))) {
            return (ArrayList<T>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }//end <T> ArrayList<T> loadList(String fn)

    private static <T> void saveList(ArrayList<T> list, String fn) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fn))) {
            oos.writeObject(list);
        } catch (IOException e) {
            System.err.println("Cannot save to " + fn + ": " + e.getMessage());
        }
        
    }//end <T> void saveList(ArrayList<T> list, String fn)
    
}//end ProgrammingExercise6
