package Assignment;
import java.util.Scanner;

public class InsertElement {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter element to insert: ");
        int element = sc.nextInt();

        System.out.print("Enter position (index): ");
        int pos = sc.nextInt();

        int[] a={1,2,3,4,5};
        int[] b=new int[a.length+1];
        for(int i=0;i< pos;i++)
        {
            b[i]=a[i];
        }


        b[pos]=element;
        for(int i=pos;i<a.length;i++)
        {
            b[i+1]=a[i];
        }

        for(int i=0;i<b.length;i++)
        {
            System.out.println(b[i]+"");
        }
    }
}
