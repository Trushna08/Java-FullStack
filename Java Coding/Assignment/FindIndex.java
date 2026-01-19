package Assignment;

public class FindIndex {
    static void main(String[] args) {
        int[] arr={1,2,3,40,50,60};
        int key=3;
       // int index=0;


        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==key)
            {
                System.out.println(i);
            }
        }
    }
}






