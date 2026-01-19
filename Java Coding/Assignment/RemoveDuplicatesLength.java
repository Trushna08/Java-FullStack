package Assignment;

public class RemoveDuplicatesLength {
    static void main(String[] args) {
        int[] arr1 = {20, 20, 30, 40, 50, 50, 50};
        int[] arr2 = new int[arr1.length];
        int rd = 0;

        arr2[rd] = arr1[0];
        for (int i = 1; i < arr1.length; i++) {
            if (arr1[i] != arr2[rd]) {
                rd++;

                arr2[rd] = arr1[i];

            }
        }

        System.out.println("New Array Implement");
            for (int i = 0; i <= rd; i++) {
                System.out.println(arr2[i]+"");
            }

            System.out.println("Length of the Array:" + (rd+1));
        }
    }