package Assignment;

//public class SumPair {
//    static void main(String[] args) {
//        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8};
//        int k = 9;
//        int sum = 0;
//
//
//        System.out.println("Sum of the pair that matches the value");
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = i + 1; j < arr.length; j++) {
//                sum = arr[i] + arr[j];
//
//                if (sum == k) {
//                    System.out.println(arr[i] + " + " + arr[j] + " sum of " + sum);
//
//                }
//            }
//        }
//    }
//}


public class SumPair {
    static void main(String[] args) {
        int[] arr ={1,2,3,4,5,6,7,8};
        int k =9;


        System.out.println("Pairs Sum of :"+k);
        for(int i=0;i< arr.length;i++)
        {
            for(int j=i+1;j< arr.length;j++)
            {
                if (arr[i]+arr[j]==k){
                    System.out.println(arr[i]+"+"+arr[j]);
                }
            }
        }
    }
}
