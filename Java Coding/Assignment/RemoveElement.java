package Assignment;

public class RemoveElement {
    static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8,9,10};
         int remove = 7;

         for(int i=0;i< arr.length;i++)
         {
             if(arr[i]==remove)
             {
                for(int j=i;j< arr.length-1;j++)
                 {
                     arr[j] =arr[j+1];

                 }
                 break;
             }
         }

        System.out.println("After removing element from an Array");
         for(int i=0;i< arr.length-1;i++)
         {
             System.out.println(arr[i]+"");
         }
    }
}
