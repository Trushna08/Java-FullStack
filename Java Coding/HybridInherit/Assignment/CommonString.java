package Assignment;

public class CommonString {
   public static void main(String[] args) {
       String[] arr1={"Trushna","Krishna","Umesh","Vaishu"};
       String[] arr2={"Umesh","Ashish","Trushna","Mum"};

       System.out.println("Common Element In String");
       for(int i=0;i< arr1.length;i++)
       {
           for(int j=0;j< arr2.length;j++)
           {
               if(arr1[i].equals(arr2[j]))
               {
                   System.out.println(arr1[i]);
                   break;
               }
           }
       }

    }
}
