/*
Isaiah Clark
6/14/2025
ProgrammingExercise3.java
COP 2551C Intro to OOP w/ Java
Descritption:
This program will allow a user to input the city
they are departing from and going to and determine
the distance between the cities while also allowing
the user to input their MPG and calculate the price
of gas to complete the trip
*/
import java.util.Scanner;
public class ProgrammingExercise3{

    // List of 10 major US cities
    static String[] cities = {
        "New York", "Los Angeles", "Chicago", "Houston", "Phoenix",
        "Philadelphia", "San Antonio", "San Diego", "Dallas", "San Jose"
    };//end of array
        
    // Distance matrix in miles 
    static int[][] distances = {
        {0, 2789, 790, 1627, 2402, 97, 1800, 2824, 1548, 2900},
        {2789, 0, 2015, 1547, 372, 2700, 1200, 120, 1435, 340},
        {790, 2015, 0, 1080, 1745, 760, 1240, 2075, 925, 2140},
        {1627, 1547, 1080, 0, 1175, 1550, 200, 1470, 240, 1800},
        {2402, 372, 1745, 1175, 0, 2360, 985, 355, 1065, 675},
        {97, 2700, 760, 1550, 2360, 0, 1700, 2750, 1460, 2850},
        {1800, 1200, 1240, 200, 985, 1700, 0, 1300, 300, 1500},
        {2824, 120, 2075, 1470, 355, 2750, 1300, 0, 1360, 460},
        {1548, 1435, 925, 240, 1065, 1460, 300, 1360, 0, 1700},
        {2900, 340, 2140, 1800, 675, 2850, 1500, 460, 1700, 0}
    };//end distances

    static Scanner scanner = new Scanner(System.in);    

  public static void main(String[] args) {
    int again;
    do {
        int depIndex = getCityIndex("departure");
        int destIndex = getCityIndex("destination");

        while (depIndex == destIndex) {
            System.out.println("Departure and destination cannot be the same. Please enter again.");
            destIndex = getCityIndex("destination");
        }//end of while

        int distance = distances[depIndex][destIndex];
        double pricePerGallon = getDoubleInput("Enter price per gallon: ");
        double mpg = getDoubleInput("Enter your vehicle's MPG: ");
        double cost = calculateRoundTripCost(distance, pricePerGallon, mpg);

        printTripSummary(depIndex, destIndex, distance, pricePerGallon, mpg, cost);

        System.out.print("Would you like to plan another trip? Enter 1 for Yes, 0 for No: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter 1 or 0: ");
            scanner.next(); // discard invalid input
        }//end of while
        again = scanner.nextInt();
        scanner.nextLine(); // consume newline
    }//end of do
     while (again == 1);

    System.out.println("Thank you for using City Distanc eCalculator!");
}//end main
    // Prompt user for city and return index
    public static int getCityIndex(String type) {
        System.out.println("Select " + type + " city from the following list:");
        for (int i = 0; i < cities.length; i++) {
            System.out.println(i + ": " + cities[i]);
        }//end for

        int index = -1;
        while (index < 0 || index >= cities.length) {
            System.out.print("Enter the number corresponding to the " + type + " city: ");
            if (scanner.hasNextInt()) {
                index = scanner.nextInt();
                scanner.nextLine(); // clear buffer
            }//end if
             else {
                scanner.nextLine(); // discard invalid input
                System.out.println("Invalid input. Please enter a number between 0 and 9.");
            }//end else
        }//end while
        return index;
    }//end getCityIndex

    // Get double input from user
    public static double getDoubleInput(String prompt) {
        double value = -1;
        while (value <= 0) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                value = scanner.nextDouble();
                scanner.nextLine(); // clear buffer
            }//end if
             else {
                scanner.nextLine(); // discard invalid input
                System.out.println("Invalid number. Please try again.");
            }//end else
        }//end while
        return value;
    }//end getDoubleInput

    // Calculate round trip cost
    public static double calculateRoundTripCost(int distance, double pricePerGallon, double mpg) {
        double gallons = (2.0 * distance) / mpg;
        return gallons * pricePerGallon;
    }//end of calculateRoundTripCost

    // Print trip summary
    public static void printTripSummary(int depIndex, int destIndex, int distance, double pricePerGallon, double mpg, double totalCost) {
        System.out.println("\n===== TRIP SUMMARY =====");
        System.out.println("From: " + cities[depIndex]);
        System.out.println("To: " + cities[destIndex]);
        System.out.println("One-way distance: " + distance + " miles");
        System.out.println("Price per gallon: $" + String.format("%.2f", pricePerGallon));
        System.out.println("Vehicle MPG: " + mpg);
        System.out.println("Total round trip cost: $" + String.format("%.2f", totalCost));
        System.out.println("========================\n");
   
   }//end printTripSummary

}//end class ProgrammingExercise3