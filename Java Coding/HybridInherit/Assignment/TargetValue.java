package Assignment;

public class TargetValue {
    static void main(String[] args) {
        int[] arr={1,2,4,5,6};
        int t=6;


        System.out.println("Target Value is:"+t);
        for(int i=0;i<arr.length;i++)
        {
            for(int j=i+1;j< arr.length;j++)
            {
              if(arr[i]+arr[j]==t)
                  System.out.println(arr[i]+"+"+arr[j]);
            }
        }
    }
}
