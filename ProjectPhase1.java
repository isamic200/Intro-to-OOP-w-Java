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
import java.util.Scanner;

public class ProjectPhase1 {

    static Fish[] fishList = new Fish[4];
    static Fisherman[] fishermen = new Fisherman[100];
    static CatchRecord[] catchRecords = new CatchRecord[100];

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Initialize the fish list
        fishList[0] = new Fish("Bass", 14, 20);
        fishList[1] = new Fish("Catfish", 12, 30);
        fishList[2] = new Fish("Trout", 15, 12);
        fishList[3] = new Fish("Walleye", 10, 15);

        // Start Program
        System.out.print("Enter 1 to Start Program or 0 to Quit: ");
        int start = scanner.nextInt();
        if (start == 0) {
            System.out.println("Goodbye!");
            return;
        }//end of if (start == 0)

        int choice = 0;
        while (choice != 5) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Fisherman Menu");
            System.out.println("2. Tournament Menu");
            System.out.println("3. Fish Menu");
            System.out.println("4. Close Tournament (Determine Winner)");
            System.out.println("5. Quit Program");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            if (choice == 1) {
                fishermanMenu(scanner);
            }//end of if (choice == 1)
             else if (choice == 2) {
                tournamentMenu(scanner);
            }//end of else if (choice == 2)
             else if (choice == 3) {
                fishMenu(scanner);
            }//end of else if (choice == 3)
             else if (choice == 4) {
                closeTournament();
            }//end of else if (choice == 4)
             else if (choice == 5) {
                System.out.println("Exiting program...");
            }//end of else if (choice == 5)
             else {
                System.out.println("Invalid choice. Try again.");
            }//end of else
        }//end of while (choice != 5)
        
    }//end of main

    public static void fishermanMenu(Scanner scanner) {
        int option = 0;
        while (option != 3) {
            System.out.println("\nFisherman Menu:");
            System.out.println("1. Register Fisherman");
            System.out.println("2. Search Fisherman");
            System.out.println("3. Back to Main Menu");
            System.out.print("Enter your choice: ");
            option = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            if (option == 1) {
                for (int i = 0; i < fishermen.length; i++) {
                    if (fishermen[i] == null) {
                        Fisherman f = new Fisherman();
                        f.inputData(scanner);
                        fishermen[i] = f;
                        System.out.println("Fisherman registered!");
                        break;
                    }//end of if (fishermen[i] == null)
                    
                }//end of for (int i = 0; i < fishermen.length; i++)
                
            }//end of if (option == 1)
             else if (option == 2) {
                System.out.print("Enter SSN to search: ");
                String ssnSearch = scanner.nextLine();
                boolean found = false;
                for (Fisherman f : fishermen) {
                    if (f != null && f.ssn.equals(ssnSearch)) {
                        f.displayData();
                        found = true;
                        break;
                    }//end of if (f != null && f.ssn.equals(ssnSearch))
                    
                }//end of for (Fisherman f : fishermen)
                if (!found) {
                    System.out.println("Fisherman not found.");
                }//end of if (!found)
                
            }//end of else if (option == 2)
             else if (option == 3) {
                // back to main
            }//end of else if (option == 3)
             else {
                System.out.println("Invalid option.");
            }//end of else
            
        }//end of while (option != 3)
    }

    public static void tournamentMenu(Scanner scanner) {
        int option = 0;
        while (option != 3) {
            System.out.println("\nTournament Menu:");
            System.out.println("1. Record a Catch");
            System.out.println("2. Search a Catch");
            System.out.println("3. Back to Main Menu");
            System.out.print("Enter your choice: ");
            option = scanner.nextInt();

            if (option == 1) {
                scanner.nextLine(); // clear buffer
                System.out.print("Enter Fisherman SSN: ");
                String ssn = scanner.nextLine();

                CatchRecord record = null;
                for (int i = 0; i < catchRecords.length; i++) {
                    if (catchRecords[i] != null && catchRecords[i].ssn.equals(ssn)) {
                        record = catchRecords[i];
                        break;
                    }//end of if (catchRecords[i] != null && catchRecords[i].ssn.equals(ssn))
                     else if (catchRecords[i] == null) {
                        record = new CatchRecord(ssn);
                        catchRecords[i] = record;
                        break;
                    }//end of else if (catchRecords[i] == null)
                    
                }//end of for (int i = 0; i < catchRecords.length; i++)

                if (record != null) {
                    System.out.println("Select Fish Type:");
                    for (int i = 0; i < fishList.length; i++) {
                        System.out.println((i + 1) + ". " + fishList[i].species);
                    }//end of for (int i = 0; i < fishList.length; i++)
                    int fishIndex = scanner.nextInt() - 1;

                    if (fishIndex >= 0 && fishIndex < fishList.length) {
                        System.out.print("Enter weight of catch in pounds: ");
                        double weight = scanner.nextDouble();
                        System.out.print("Enter size of catch in inches: ");
                        double size = scanner.nextDouble();

                        boolean accepted = record.addCatch(fishIndex, weight, size, fishList);
                        if (accepted) {
                            System.out.println("Catch recorded!");
                        }
                    }//end of if (fishIndex >= 0 && fishIndex < fishList.length)
                     else {
                        System.out.println("Invalid fish selection.");
                    }//end of else
                    
                }//end of if (record != null)
                else {
                    System.out.println("Unable to record catch.");
                }//end of else

            }//end of if (option == 1) 
            else if (option == 2) {
                scanner.nextLine(); // clear buffer
                System.out.print("Enter SSN to search: ");
                String ssn = scanner.nextLine();
                boolean found = false;
                for (CatchRecord record : catchRecords) {
                    if (record != null && record.ssn.equals(ssn)) {
                        record.displayScore();
                        found = true;
                        break;
                    }//end of if (record != null && record.ssn.equals(ssn))
                    
                }//end of for (CatchRecord record : catchRecords)
                if (!found) {
                    System.out.println("No catch record found for this SSN.");
                }//end of if (!found)

            }//end of else if (option == 2)
            else if (option == 3) {
                // return to main
            }//end of else if (option == 3) 
            else {
                System.out.println("Invalid option.");
            }//end of else
            
        }//end of whil (option != 3)
        
    }//end of tournamentMenu

    public static void fishMenu(Scanner scanner) {
        int option = 0;
        while (option != 2) {
            System.out.println("\nFish Menu:");
            System.out.println("Available Fish:");
            for (int i = 0; i < fishList.length; i++) {
                System.out.println((i + 1) + ". " + fishList[i].species);
            }//end of for (int i = 0; i < fishList.length; i++)

            System.out.println("\n1. View Fish Info");
            System.out.println("2. Back to Main Menu");
            System.out.print("Enter your choice: ");
            option = scanner.nextInt();

            if (option == 1) {
                System.out.print("Enter number of fish to view (1-" + fishList.length + "): ");
                int fishIndex = scanner.nextInt();
                if (fishIndex >= 1 && fishIndex <= fishList.length) {
                    fishList[fishIndex - 1].displayFish();
                }//end of if (fishIndex >= 1 && fishIndex <= fishList.length)
                else {
                    System.out.println("Invalid fish number.");
                }//end of else
                
            }//end of if (option == 1) 
            else if (option == 2) {

            }//end of else if (option == 2)
            else {
                System.out.println("Invalid option.");
            }//end of else
            
        }//end of while (option !=2)
        
    }//end of fishMenu

    public static void closeTournament() {
        CatchRecord winner = null;
        int highestScore = -1;

        for (CatchRecord record : catchRecords) {
            if (record != null) {
                int score = record.calculateScore();
                record.displayScore();
                if (score > highestScore) {
                    highestScore = score;
                    winner = record;
                }//end of if (score > highestScore)
                
            }//end of (record != null)
            
        }//end of for (CatchRecord record : catchRecords)

        if (winner != null) {
            System.out.println("\n--- TOURNAMENT WINNER ---");
            winner.displayScore();
        }//end of if (winner != null)
        else {
            System.out.println("No catches recorded. No winner.");
        }//end of else
        
    }//end of closeTournament
    
}//end of ProjectPhase1

//Supporting Classes

class Fish {
    String species;
    int sizeLimit;
    int bagLimit;

    public Fish(String species, int sizeLimit, int bagLimit) {
        this.species = species;
        this.sizeLimit = sizeLimit;
        this.bagLimit = bagLimit;
    }//end of Fish(String species, int sizeLimit, int bagLimit)

    public void displayFish() {
        System.out.println("\n--- Fish Details ---");
        System.out.println("Species: " + species);
        System.out.println("Size Limit: " + sizeLimit);
        System.out.println("Bag Limit: " + bagLimit);
    }//end of displayFish
    
}//end of class Fish

class Fisherman {
    String ssn;
    String firstName;
    String lastName;
    String phone;
    String email;

    public void inputData(Scanner scanner) {
        System.out.print("Enter SSN: ");
        ssn = scanner.nextLine();
        System.out.print("Enter First Name: ");
        firstName = scanner.nextLine();
        System.out.print("Enter Last Name: ");
        lastName = scanner.nextLine();
        System.out.print("Enter Phone Number: ");
        phone = scanner.nextLine();
        System.out.print("Enter Email: ");
        email = scanner.nextLine();
    }//end of inputData(Scanner scanner)

    public void displayData() {
        System.out.println("\n--- Fisherman Information ---");
        System.out.println("SSN: " + ssn);
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
    }//end of displayData
    
}//end of class Fisherman

class CatchRecord {
    String ssn;
    double[] weights = new double[4]; // total weight per species
    int[] counts = new int[4];        // number of fish per species

    public CatchRecord(String ssn) {
        this.ssn = ssn;
    }//end of CatchRecord(String ssn)

    public boolean addCatch(int fishIndex, double weight, double size, Fish[] fishList) {
        if (size < fishList[fishIndex].sizeLimit) {
            System.out.println("Fish rejected: Size below limit (" + fishList[fishIndex].sizeLimit + " inches).");
            return false;
        }//end of if (size < fishList[fishIndex].sizeLimit)
        if (counts[fishIndex] >= fishList[fishIndex].bagLimit) {
            System.out.println("Fish rejected: Bag limit reached (" + fishList[fishIndex].bagLimit + " fish).");
            return false;
        }//end of if (counts[fishIndex] >= fishList[fishIndex].bagLimit)

        weights[fishIndex] += weight;
        counts[fishIndex]++;
        return true;
    }//end of addCatch

    public int calculateScore() {
        return (int)(weights[0] * 5 + weights[1] * 2 + weights[2] * 7 + weights[3] * 3);
    }//end of calculateScore

    public void displayScore() {
        System.out.println("\nSSN: " + ssn);
        System.out.println("Bass: " + counts[0] + " fish, " + weights[0] + " lbs × 5 = " + (int)(weights[0]*5));
        System.out.println("Catfish: " + counts[1] + " fish, " + weights[1] + " lbs × 2 = " + (int)(weights[1]*2));
        System.out.println("Trout: " + counts[2] + " fish, " + weights[2] + " lbs × 7 = " + (int)(weights[2]*7));
        System.out.println("Walleye: " + counts[3] + " fish, " + weights[3] + " lbs × 3 = " + (int)(weights[3]*3));
        System.out.println("Total Score: " + calculateScore());
    }//end of displayScore
    
}//end of class CatchRecord
