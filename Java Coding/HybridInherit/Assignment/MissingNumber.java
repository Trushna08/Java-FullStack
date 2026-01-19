package Assignment;

public class MissingNumber {
    static void main(String[] args) {
        int[] arr ={1,3,4,5,6,7,8};
        int n =8;

        int total = n*(n+1)/2;   //natural formula
        int sum =0;

        for(int i=0;i< arr.length;i++)
        {
            sum = sum + arr[i];
        }

        int mis= total - sum;

        System.out.println("Missing Numbers:"+ mis);
    }
}
