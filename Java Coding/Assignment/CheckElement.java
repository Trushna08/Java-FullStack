package Assignment;
import java.util.Scanner;

public class CheckElement {
   static void main(String[] args) {

       Scanner sc =new Scanner(System.in);

       int[] arr = {10, 20, 30, 40, 50, 60};

       System.out.println("Search Element in the Array:");
       int check = sc.nextInt(); //int check=10;
       boolean found = false;

       for (int i = 0; i < arr.length; i++) {
           if (arr[i] == check) {
               found = true;
               break;
           }
   }

       if(found)
       {
           System.out.println("Element Found");
       }
       else
       {
           System.out.println("Element Not Found");
       }
       sc.close();

    }
}
