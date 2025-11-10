public class Main {

   public static void main(String []args) {
      System.out.println("Welcome to Magic 8 Ball! Think of a question..."); 

      // generate a random integer between 1-and 10 
      int num = (int) (Math.random() * 10) + 1;
      System.out.println(num); 

      double luck = (Math.random() * 1); 
      System.out.println(luck); 

      // Conditional block to test the value of NUM 
      if (num == 10) {
         System.out.println("hi"); 
      }

      else if (num == 9) {
         System.out.println("qwertyuiop"); 
      }

      else if (num == 8) {
         System.out.println("robot"); 
      }

      else if (num == 7) {
         System.out.println("DANNY"); 
      }

      else if (num == 6) {
         System.out.println("67");
      }

      else if (num == 5) {
         System.out.println("mr. j");
      }

      else if (num == 4) {
         System.out.println("41"); 
      }

      else if (num == 3) {
         System.out.println("India"); 
      }

      else if (num == 2) {
         System.out.println("USA"); 
      }

      else {
         System.out.println("we done"); 
      }

      if (luck >= 0.5) {
         System.out.println("Lucky!");
      }

      else {
         System.out.println("Unlucky"); 
      }

   } // close main method 
} // close class 
