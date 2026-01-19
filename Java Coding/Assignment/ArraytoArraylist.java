//package Assignment;
//
//import java.util.ArrayList;
//
//public class ArraytoArraylist {
//    public static void main(String[] args) {
//        ArrayList<Integer> A1 = new ArrayList<>();
//
//        A1.add(10);
//        A1.add(20);
//        A1.add(30);
//
//        System.out.println(A1);
//
//    }
//}



package Assignment;

import java.util.ArrayList;

public class ArraytoArraylist {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6};
        ArrayList<Integer> A1 = new ArrayList<>();


//        for(int i:arr)
//        {
//            A1.add(i);
//        }


        for(int i=1;i< arr.length;i++)
        {
            A1.add(i);
        }
        A1.add(7);
        A1.add(8);

        System.out.println(A1);

    }
}


