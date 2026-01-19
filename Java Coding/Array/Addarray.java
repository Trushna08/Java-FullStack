package Array;

public class Addarray {
    static void main(String[] args) {
        int[] arr = {10, 300, 40, 60, 70, 80, 200};
        int a = 0;

        for (int i = 0; i < arr.length; i++) {
            a = a + arr[i];
        }

        System.out.println("Element of Array:" + a);
    }
}