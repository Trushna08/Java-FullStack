package Array;

public class Odd {
    static void main(String[] args) {
        int[] arr={1,3,35,7,9,20,24};

        System.out.println("Odd Element in the Array");

        for(int i=0;i<arr.length;i++)
        {
            if(arr[i] % 2!= 0)
            {
                System.out.println(arr[i]);
            }
        }
    }
}
