package Assignment;

public class SecondLarge {
    static void main(String[] args) {
        int[] arr={32,44,40,20,30,88,6};

        int max=arr[0];
        int secondMax=arr[0];

        for(int i=0;i< arr.length;i++)
        {
            if(arr[i]>max)
            {
                max=arr[i];
            }
        }

        for(int i=0;i< arr.length;i++)
        {
            if(arr[i]!=max && arr[i]>secondMax)
            {
                secondMax=arr[i];
            }
        }
        System.out.println("Second Largest Element:" + secondMax);
    }
}
