package Assignment;

public class RemoveDuplicate {

    public static void main(String[] args) {

        int[] arr1 = {1, 2, 2, 3, 3, 4, 5, 6, 6};
        int[] arr2 = new int[arr1.length];

        int rd = 0; // index for result array

        arr2[rd] = arr1[0];

        for (int i = 1; i < arr1.length; i++) {
            if (arr1[i] != arr2[rd]) {
                rd++;
                arr2[rd] = arr1[i];
            }
        }

        System.out.println("After Removing Duplicate Elements:");
        for (int i = 0; i <= rd; i++) {
            System.out.println(arr2[i]);
        }
    }
}
