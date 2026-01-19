package Assignment;

import java.util.ArrayList;

public class ArraylistToArray {
    static void main(String[] args) {
        ArrayList<Integer> A1 = new ArrayList<>();

        A1.add(10);
        A1.add(20);
        A1.add(30);
        A1.add(40);

        Integer[] arr = A1.toArray(new Integer[0]);

        for (int i=0;i< arr.length;i++)
        {
            System.out.println(arr[i]);
        }

    }
}
