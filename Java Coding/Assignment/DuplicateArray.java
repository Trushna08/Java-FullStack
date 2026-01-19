package Assignment;

public class DuplicateArray {
    static void main(String[] args) {
        int[] arr={1,2,3,2,1,4,5,6,5};

        System.out.println("Duplicate Element");
        for(int i=0;i< arr.length;i++)
        {
            for(int j=i+1;j< arr.length;j++)
            {
                if(arr[i]==arr[j]) {


                    System.out.println(arr[i]);
                    break;
                }
            }
        }
    }
}
