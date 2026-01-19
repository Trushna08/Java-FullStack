package Array;

import javax.net.ssl.SNIHostName;

public class Addevenodd {
    static void main(String[] args) {
        int[] arr={1,24,35,67,7,9,27,24,20,40,60};
        int evenSum=0;
        int oddSum=0;

        for(int i=0;i< arr.length;i++)
        {
            if(arr[i] % 2 ==0)
            {
                evenSum = evenSum + arr[i];
            }
            else{
                oddSum = oddSum + arr[i];
            }
        }
        System.out.println("Element of Even Numbers:"+evenSum);
        System.out.println("Element of Odd Numbers:"+oddSum);
    }
}
