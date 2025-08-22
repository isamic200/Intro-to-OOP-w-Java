/*
Isaiah Clark
COP2551C Intro to OOP Java
Programming Exercise 2
6/01/2025
Description:
This program will prompt the user to infer
whether the results of the two di added
together are odd or even and return the results
of your game after it will prompt you to play
again and display your results for all of your
games when you decide to sotp playing
*/

import java.util.Scanner;

public class ProgrammingExercise2{

   //declare variables and scanner
   static Scanner get = new Scanner(System.in);
   static int dice1 = 0;
   static int dice2 = 0;
   static int results = 0;
   static int userGuess = 0;
   static boolean isEven = results % 2 == 0;
   static int gamesPlayed = 0;
   static int gamesWon = 0;
   static int gamesLost= 0;
   static int proceed = 1;

   public static void main(String[]args){
   
      while(proceed == 1){
      
      //Pass the methods
      User_input();
      Random();
      Results();
      Again();
      
      }//end of while 
      
      //Include display after while so that it shows the results when terminated
      DisplayResults();  
      
      System.out.println("Goodbye");
      
   }//end of main   
   
   public static int Random(){
   
      //state variable and create method to return random numbers between 1-6
      dice1 = (int)(Math.random()*6)+1;
      dice2 = (int)(Math.random()*6)+1;
      results = dice1 + dice2;
      
      System.out.println("The number generated is: " + results + "\n");
      
   
      return dice1 + dice2;
   }//end of method Random1
   
   public static int User_input(){
   
      System.out.println("Do you think the result will be even or odd?\n");
      System.out.println("Enter 1 for even or 0 for odd");           
      userGuess = get.nextInt();
      
         //create if statement to verify valid input
         while( userGuess != 1 && userGuess != 0){
         
         System.out.println("Invalid input! Enter either 1 for even" +
                            " or 0 for odd");
         userGuess = get.nextInt();
                           
         }//end if statement
         
      return userGuess;
         
   }//end of method User_input
   
   public static void Results(){
      
      if(isEven && userGuess == 1){
         
         System.out.println("You win." + "\n");
         gamesWon++;
         gamesPlayed++;
            
      }//end if
      
         else{
         
         System.out.println("You lose." + "\n");
         gamesLost++;
         gamesPlayed++;
         
         }//end of else
         
   }//end of method Results
   
   public static int Again(){
   
      System.out.println("Would you like to play again?" + "\n" +
                         " Enter 1 for yes or 0 for no.");
      proceed = get.nextInt();
   
         if(proceed != 1 && proceed != 0){
      
            System.out.println("Invalid input! Enter either 1 or 0");
            proceed = get.nextInt();
      
         }//end if statement
         
   return proceed;
   }//end of method Again
   
   public static void DisplayResults(){
   
      System.out.println("\n" + "The amount of games you played:\n " + gamesPlayed);
      System.out.println("The amount of games you won:\n " + gamesWon);   
      System.out.println("The amount of games you lost:\n " + gamesLost + "\n");
      
   }//end of method DisplayResults
      
}//end of class