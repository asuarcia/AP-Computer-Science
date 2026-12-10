/*
  Aitor Suarez
  Chp 02
  Program 8

 * MagpieRunner.java
 * A program to carry on conversations with a human user.
 * Create a Magpie, give it user input, and print its replies.
 */

import java.util.Scanner;
public class MagpieRunner {
   public static void main(String[] args) {
      Magpie4 maggie = new Magpie4();  // creates a Magpie4 object named maggie
      String greeting = maggie.getGreeting();
      System.out.println(greeting);

      Scanner in = new Scanner(System.in);

      String statement = in.nextLine();

      while (!statement.equals("Bye")) {
         String response = maggie.getResponse(statement);
         System.out.println(response);
         statement = in.nextLine();
      }
      in.close();
   }
}