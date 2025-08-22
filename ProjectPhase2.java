/*
Isaiah Clark
6/15/2025
COP2551C Intro to OOP Java
Brian Holbert
Description:
This program is designed to allow a user to 
store their data and the types of fishes that 
they caught and allow the user to search their information
and display all of the information they stored for themselves as well
*/

import java.util.*;
import java.text.*;

// ----- Main Program -----
public class ProjectPhase2 {

    static Fish[] fishList = new Fish[4];
    static List<Professional> professionals = new ArrayList<>();
    static List<Amateur> amateurs = new ArrayList<>();
    static List<Child> children = new ArrayList<>();
    static List<CatchRecord> catchRecords = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        fishList[0] = new Fish("Bass", 14, 20);
        fishList[1] = new Fish("Catfish", 12, 30);
        fishList[2] = new Fish("Trout", 15, 12);
        fishList[3] = new Fish("Walleye", 10, 15);

        System.out.print("Enter 1 to Start Program or 0 to Quit: ");
        if (scanner.nextInt() == 0) {
            System.out.println("Goodbye!");
            scanner.close();
            return;
        }
        scanner.nextLine();

        int choice;
        do {
            System.out.println("\nMain Menu:");
            System.out.println("1. Fisherman Menu");
            System.out.println("2. Tournament Menu");
            System.out.println("3. Fish Menu");
            System.out.println("4. Close Tournament");
            System.out.println("5. Quit");
            System.out.print("Choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> fishermanMenu(scanner);
                case 2 -> tournamentMenu(scanner);
                case 3 -> fishMenu(scanner);
                case 4 -> closeTournament();
                case 5 -> System.out.println("Exiting program...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 5);

        scanner.close();
    }

    public static void fishermanMenu(Scanner scanner) {
        int option;
        do {
            System.out.println("\nFisherman Type Menu:");
            System.out.println("1. Professional");
            System.out.println("2. Amateur");
            System.out.println("3. Child");
            System.out.println("4. Go Back");
            System.out.print("Choice: ");
            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> subFishermanMenu(scanner, "Professional");
                case 2 -> subFishermanMenu(scanner, "Amateur");
                case 3 -> subFishermanMenu(scanner, "Child");
                case 4 -> {}
                default -> System.out.println("Invalid choice.");
            }
        } while (option != 4);
    }

    public static void subFishermanMenu(Scanner scanner, String type) {
        int opt;
        do {
            System.out.println("\n" + type + " Menu:");
            System.out.println("1. Register " + type);
            System.out.println("2. Search " + type);
            System.out.println("3. Go Back");
            System.out.print("Choice: ");
            opt = scanner.nextInt();
            scanner.nextLine();

            switch (opt) {
                case 1 -> {
                    switch (type) {
                        case "Professional" -> {
                            Professional p = new Professional();
                            p.inputData(scanner);
                            professionals.add(p);
                            System.out.println("Professional Registered.");
                        }
                        case "Amateur" -> {
                            Amateur a = new Amateur();
                            a.inputData(scanner);
                            amateurs.add(a);
                            System.out.println("Amateur Registered.");
                        }
                        case "Child" -> {
                            Child c = new Child();
                            c.inputData(scanner, professionals, amateurs);
                            if (c.isValid()) {
                                children.add(c);
                                System.out.println("Child Registered.");
                            }
                        }
                    }
                }
                case 2 -> {
                    System.out.print("Enter SSN to search: ");
                    String ssn = scanner.nextLine();
                    boolean found = false;
                    List<? extends Fisherman> list = switch (type) {
                        case "Professional" -> professionals;
                        case "Amateur" -> amateurs;
                        case "Child" -> children;
                        default -> null;
                    };
                    if (list != null) {
                        for (Fisherman f : list) if (f.ssn.equals(ssn)) {
                            f.displayData();
                            found = true;
                            break;
                        }
                    }
                    if (!found) System.out.println(type + " not found.");
                }
                case 3 -> {}
                default -> System.out.println("Invalid option.");
            }
        } while (opt != 3);
    }

    public static void tournamentMenu(Scanner scanner) {
        int option;
        do {
            System.out.println("\nTournament Menu:");
            System.out.println("1. Record a Catch");
            System.out.println("2. Search a Catch");
            System.out.println("3. Back");
            System.out.print("Choice: ");
            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> {
                    System.out.print("Enter Fisherman SSN: ");
                    String ssn = scanner.nextLine();
                    if (!isRegisteredSSN(ssn)) {
                        System.out.println("No registered fisherman with that SSN.");
                        break;
                    }
                    CatchRecord r = catchRecords.stream()
                        .filter(x -> x.ssn.equals(ssn))
                        .findFirst()
                        .orElseGet(() -> {
                            CatchRecord cr = new CatchRecord(ssn);
                            catchRecords.add(cr);
                            return cr;
                        });

                    System.out.println("Select Fish:");
                    for (int i = 0; i < fishList.length; i++)
                        System.out.printf("%d. %s%n", i + 1, fishList[i].species);
                    int idx = scanner.nextInt() - 1;
                    if (idx < 0 || idx >= fishList.length) {
                        System.out.println("Invalid selection.");
                        break;
                    }
                    System.out.print("Enter weight (lbs): ");
                    double w = scanner.nextDouble();
                    System.out.print("Enter size (inches): ");
                    double s = scanner.nextDouble();
                    scanner.nextLine();

                    if      (r.addCatch(idx, w, s, fishList))
                        System.out.println("Catch recorded!");
                }
                case 2 -> {
                    System.out.print("Enter SSN: ");
                    String ssn = scanner.nextLine();
                    catchRecords.stream()
                        .filter(x -> x.ssn.equals(ssn))
                        .findFirst()
                        .ifPresentOrElse(
                            CatchRecord::displayScore,
                            () -> System.out.println("No catch record found.")
                        );
                }
                case 3 -> {}
                default -> System.out.println("Invalid option.");
            }
        } while (option != 3);
    }

    public static boolean isRegisteredSSN(String ssn) {
        return professionals.stream().anyMatch(f -> f.ssn.equals(ssn))
            || amateurs.stream().anyMatch(f -> f.ssn.equals(ssn))
            || children.stream().anyMatch(f -> f.ssn.equals(ssn));
    }

    public static void fishMenu(Scanner scanner) {
        int opt;
        do {
            System.out.println("\nFish Menu:");
            for (int i = 0; i < fishList.length; i++)
                System.out.printf("%d. %s%n", i + 1, fishList[i].species);
            System.out.println("1. View Fish Info");
            System.out.println("2. Back");
            System.out.print("Choice: ");
            opt = scanner.nextInt();
            scanner.nextLine();

            if (opt == 1) {
                System.out.print("Select 1–" + fishList.length + ": ");
                int idx = scanner.nextInt();
                scanner.nextLine();
                if (idx >= 1 && idx <= fishList.length) {
                    fishList[idx - 1].displayFish();
                } else {
                    System.out.println("Invalid fish number.");
                }
            }
        } while (opt != 2);
    }

    public static void closeTournament() {
        if (catchRecords.isEmpty()) {
            System.out.println("No catches recorded.");
            return;
        }
        double bestScore = -1;
        CatchRecord winner = null;
        for (CatchRecord r : catchRecords) {
            String type = getType(r.ssn);
            double sc = r.calculateScore(type);
            r.displayScore();
            System.out.printf("Score (%s): %.2f%n", type, sc);
            if (sc > bestScore) {
                bestScore = sc;
                winner = r;
            }
        }
        if (winner != null) {
            System.out.println("\n--- WINNER ---");
            winner.displayScore();
            System.out.printf("Winning Score: %.2f%n", bestScore);
        }
    }

    static String getType(String ssn) {
        if (professionals.stream().anyMatch(f -> f.ssn.equals(ssn))) return "Professional";
        if (amateurs.stream().anyMatch(f -> f.ssn.equals(ssn))) return "Amateur";
        if (children.stream().anyMatch(f -> f.ssn.equals(ssn))) return "Child";
        return "";
    }
}

// ----- CatchRecord -----
class CatchRecord {
    String ssn;
    int totalFish;
    double totalWeight;
    int[] counts = new int[4];
    double[] weights = new double[4];

    public CatchRecord(String ssn) { this.ssn = ssn; }

    public boolean addCatch(int i, double w, double size, Fish[] fishList) {
        String type = ProjectPhase2.getType(ssn);
        boolean ok;
        if (type.equals("Professional")) {
            ok = size >= fishList[i].sizeLimit && counts[i] < fishList[i].bagLimit;
        } else {
            ok = totalFish < 40;
        }
        if (!ok) {
            System.out.println("Catch rejected by rules.");
            return false;
        }
        counts[i]++; weights[i] += w;
        totalFish++; totalWeight += w;
        return true;
    }

    public double calculateScore(String type) {
        if (type.equals("Professional")) {
            return weights[0]*5 + weights[1]*2 + weights[2]*7 + weights[3]*3;
        } else {
            return totalWeight;
        }
    }

    public void displayScore() {
        System.out.println("\nRecord for SSN: " + ssn);
        System.out.println("Total fish: " + totalFish + ", Total weight: " + totalWeight);
    }
}

// ----- Fisherman Hierarchy -----
class Fisherman {
    String ssn, firstName, lastName, phone, email;

    public void inputData(Scanner scanner) {
        System.out.print("Enter SSN (9 digits): ");
        ssn = scanner.nextLine();
        while (!ssn.matches("\\d{9}")) {
            System.out.print("Invalid. Re-enter SSN (9 digits): ");
            ssn = scanner.nextLine();
        }
        System.out.print("First Name: "); firstName = scanner.nextLine();
        System.out.print("Last Name: "); lastName = scanner.nextLine();
        System.out.print("Phone: "); phone = scanner.nextLine();
        System.out.print("Email: "); email = scanner.nextLine();
    }

    public void displayData() {
        System.out.println("\n--- Fisherman Info ---");
        System.out.println("SSN: " + ssn);
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
    }
}

class Professional extends Fisherman {
    String license, state, expiration;

    @Override
    public void inputData(Scanner s) {
        super.inputData(s);
        System.out.print("License (10 digits): ");
        license = s.nextLine();
        while (!license.matches("\\d{10}")) {
            System.out.print("Invalid. Re-enter license (10 digits): ");
            license = s.nextLine();
        }
        System.out.print("State (2-letter): ");
        state = s.nextLine().toUpperCase();
        while (!state.matches("[A-Z]{2}")) {
            System.out.print("Invalid. Re-enter state: ");
            state = s.nextLine().toUpperCase();
        }
        System.out.print("Expiration (MM/dd/yyyy): ");
        expiration = s.nextLine();
        while (!isValidDate(expiration)) {
            System.out.print("Invalid. Re-enter date: ");
            expiration = s.nextLine();
        }
    }

    private boolean isValidDate(String date) {
        DateFormat df = new SimpleDateFormat("MM/dd/yyyy");
        df.setLenient(false);
        try {
            df.parse(date);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    @Override
    public void displayData() {
        super.displayData();
        System.out.println("License: " + license);
        System.out.println("State: " + state);
        System.out.println("Expiration: " + expiration);
    }
}

class Amateur extends Fisherman {
    int age;
    String residency;

    @Override
    public void inputData(Scanner s) {
        super.inputData(s);
        System.out.print("Age (>=18): ");
        age = s.nextInt();
        s.nextLine();
        while (age < 18) {
            System.out.print("Invalid. Age >=18: ");
            age = s.nextInt();
            s.nextLine();
        }
        System.out.print("Residency (resident/non-resident): ");
        residency = s.nextLine().toLowerCase();
        while (!residency.equals("resident") && !residency.equals("non-resident")) {
            System.out.print("Invalid. Re-enter residency: ");
            residency = s.nextLine().toLowerCase();
        }
    }

    @Override
    public void displayData() {
        super.displayData();
        System.out.println("Age: " + age);
        System.out.println("Residency: " + residency);
    }
}

class Child extends Fisherman {
    int age;
    String parentSSN;
    private boolean valid = false;

    public void inputData(Scanner s, List<Professional> pros, List<Amateur> amps) {
        System.out.print("Parent/Guardian SSN: ");
        parentSSN = s.nextLine();
        boolean match = pros.stream().anyMatch(f -> f.ssn.equals(parentSSN))
                     || amps.stream().anyMatch(f -> f.ssn.equals(parentSSN));
        if (!match) {
            System.out.println("Parent/guardian must be registered.");
            return;
        }
        super.inputData(s);
        System.out.print("Age (<18): ");
        age = s.nextInt();
        s.nextLine();
        while (age >= 18) {
            System.out.print("Invalid. Age <18: ");
            age = s.nextInt();
            s.nextLine();
        }
        valid = true;
    }

    public boolean isValid() { return valid; }

    @Override
    public void displayData() {
        super.displayData();
        System.out.println("Age: " + age);
        System.out.println("Parent SSN: " + parentSSN);
    }
}

// ----- Fish Class -----
class Fish {
    String species;
    int sizeLimit, bagLimit;
    public Fish(String s, int sl, int bl) {
        species = s; sizeLimit = sl; bagLimit = bl;
    }
    public void displayFish() {
        System.out.println("\nFish: " + species + " | Size Min: " + sizeLimit + " in | Bag Limit: " + bagLimit);
    }
}
