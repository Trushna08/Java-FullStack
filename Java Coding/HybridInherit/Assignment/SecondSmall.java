package Assignment;

public class SecondSmall {
    static void main(String[] args) {
        int[] a={2,34,56,6,7,8,9};

        int min = a[0];
        int secondMin = Integer.MAX_VALUE;

        for(int i=0;i< a.length;i++)
        {
            if(a[i]<min)
            {
                min = a[i];
            }
        }

        for(int i=0;i< a.length;i++)
        {
            if(a[i]!=min && a[i]<secondMin)
            {
                secondMin=a[i];
            }
        }
        System.out.println("Second Smallest Element:"+secondMin);
    }
}
