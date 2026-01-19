package Assignment;

public class CheckZeroMinusOne {
    static void main(String[] args) {
        int[] aa= {2,3,4,5,6,7,8,9};
        boolean result = true;

        for (int i=0;i<aa.length;i++)
        {
            if(aa[i]==0 || aa[i]==-1)
            {
                result = false;
                break;
            }
        }

        if(result)
        {
            System.out.println("Array Don't have 0 & 1");
        }
        else
        {
            System.out.println("Array Contains 0 & 1");
        }
    }
}
