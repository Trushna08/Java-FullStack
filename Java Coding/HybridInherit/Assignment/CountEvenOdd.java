package Assignment;

public class CountEvenOdd {
    static void main(String[] args) {
        int[] arr = {1,2,5,6,7,8,4,9,7,0,9};
        int even =0;
        int odd =0;

        for(int i=0;i<arr.length;i++)
        {
            if (arr[i]%2==0)
            {
                even++;
            }
            else {
                odd++;
            }
        }

        System.out.println("Total Even Numbers:"+ even);
        System.out.println("Total Odd Numbers:"+ odd);
    }
}
