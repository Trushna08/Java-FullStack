package Assignment;

public class DuplicateString {
    public static void main(String[] args) {
        String[] arr={"Trushna","krishna","Aaru","Trushna","Umesh","Vaishnavi",};

        System.out.println("Duplicate String in Code:");
        for(int i=0;i<arr.length;i++)
        {
            for(int j=i+1;j< arr.length;j++)
            {
                if(arr[i].equals(arr[j]))
                   // if (arr[i].equals(arr[j]))
                {
                    System.out.println(arr[i]);
                    break;
                }
            }
        }
    }
}
