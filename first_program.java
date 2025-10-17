
import java.util.Scanner;
class first_program {
    public static void main(String_Practice[] args) {
      int number;
      System.out.println("Enter the number:");
      Scanner input = new Scanner (System.in);
      
       number = input.nextInt();
      System.out.println("Your number is:" + number);
      input.close();
    }
}
