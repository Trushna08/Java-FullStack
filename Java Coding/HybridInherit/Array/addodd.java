package Array;

public class addodd {
    static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8,9,10};
        int OddSum=0;

        for(int i=0;i<arr.length;i++)
        {
            if(arr[i] % 2!=0){
                OddSum = OddSum + arr[i];
            }
        }
        System.out.println("Addition of an Odd Numbers:"+OddSum);
    }
}
