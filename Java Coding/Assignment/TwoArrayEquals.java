package Assignment;
import java.util.Arrays;

public class TwoArrayEquals {
    static void main(String[] args) {
        int[] arr1={1,5,4,3,2};
        int[] arr2={3,4,5,2,1};

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        if(Arrays.equals(arr1,arr2))
        {
            System.out.println("Array are Equals");
        }
        else
        {
            System.out.println("Array are not Equals");
        }
    }
}
