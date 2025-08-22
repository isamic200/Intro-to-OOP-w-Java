/*
Isaiah Clark
5/15/2025
COP2551C: Intro to OOP Java Programming
Description:
This program will allow the user to quit or
start the program and also convert their
temperature to either celsius or faranheit
*/

//import the scanner
import java.util.Scanner;
public class ProgrammingExercise1{

   public static void main(String[]args){
      
      //Create Variables
      int answer         = 1;
      int input          = 1;
      double celsius     = 0;
      double temperature = 0;
      
      //Create Scanner
      Scanner get = new Scanner(System.in);
      
      //Create while loop to allow the program to continue
      while (answer == 1){
      
         System.out.println("Enter you temperature");
         temperature = get.nextDouble();
         System.out.println("Enter 1 to display in faranheit or 0 to display " +
                            " in celsius");
         input = get.nextInt();
         
            if(input != 1 && input != 0){
                  
               System.out.println("Last chance, enter either 1 " +
                                  " for faranheit or 0 for celsius");
               input = get.nextInt();
                     
            }//end if statement input != 1 && input != 0
         
            if(input == 1){
            
               System.out.println("Your temperature is " + temperature + 
                                  " degrees faranheit");
                                  
            }//end if statement input == 1
                                            
               if (input == 0){
               
                  celsius = (temperature - 32)/1.8;
                  System.out.println("Your temperature is " + celsius +
                                     " degrees celsius");
                                     
               }//end if statement input == 0
                                    
      System.out.println("Would you like to continue? Enter 1 for yes 0 for no");
      answer = get.nextInt();
         
         if(answer != 1 && answer != 0){
            System.out.println("Invalid input! Enter 1 for yes or 0 for no");
            answer = get.nextInt();
            
         }//end if statement answer !=1 && answer != 0

      }//end while loop answer = 1      
         
   }//end main

}//end class