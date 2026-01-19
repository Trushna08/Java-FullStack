package Assignment;

public class AverageMaxMin {
    static void main(String[] args) {
        int[] arr = {2,90,70,80,44,12,30,40,4,60};
        int max = arr[0];
        int min = arr[0];
        int sum=0;

        for(int i=0;i<arr.length;i++)
        {
            sum = sum + arr[i];

            if(arr[i]>max)
            {
                max=arr[i];
            }
            else if (arr[i]<min)
            {
                min=arr[i];
            }
        }

//        int adsum = sum - max - min;
//        int num = arr.length-2;
//
//
//        int avg = adsum/num;

        int avg = (sum-max-min)/(arr.length-2);


        System.out.println("Maximum:"+ max);
        System.out.println("Minimum:"+ min);
        System.out.println("Average of Max & Min :"+ avg);
    }
}
