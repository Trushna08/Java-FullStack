package Assignment;

public class ArrayAverage {
    static void main(String[] args) {
        int[] arr={10,20,30,40,50};
        int Sum=0;

        for(int i=0;i<arr.length;i++)
        {
            Sum = Sum + arr[i];
        }
        double avg = (double) Sum / arr.length;
        System.out.println(avg);
    }
}
