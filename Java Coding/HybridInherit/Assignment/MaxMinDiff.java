package Assignment;

public class MaxMinDiff {
    static void main(String[] args) {
        int[] a1 = {20,70,90,2,30,3,40,50,1};
        int max = a1[0];
        int min = a1[0];

        for(int i=1;i< a1.length;i++)
        {
            if(a1[i]>max)
            {
                max = a1[i];
            }
            else if (a1[i] < min)
            {
                min = a1[i];
            }
        }

        int diff = max - min;

        System.out.println("Max Number:"+ max);
        System.out.println("Min Number:"+ min);
        System.out.println("Difference between Max & Min:"+diff);

    }
}
