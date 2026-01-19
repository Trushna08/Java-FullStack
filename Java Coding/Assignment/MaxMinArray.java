package Assignment;

public class MaxMinArray {
    static void main(String[] args) {
        int[] arr={11,24,25,35,4,8,56,78};

        int max= arr[0];
        int min= arr[1];

        for(int i=1;i< arr.length;i++) {
            if (arr[i] > max) {
                max = arr[i];

            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("Max Element:"+max);
        System.out.println("Min Element:"+min);

    }
}
