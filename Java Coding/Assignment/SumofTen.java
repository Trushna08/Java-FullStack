package Assignment;

public class SumofTen {
    static void main(String[] args) {
        int[] a ={10,3,4,10,2,10,3};
        int sum =0;

        for (int i=0;i< a.length;i++)
        {
            if(a[i]==10)
            {
                sum += 10;
            }
        }

        boolean result = (sum == 30);


        System.out.println(result);
    }
}
