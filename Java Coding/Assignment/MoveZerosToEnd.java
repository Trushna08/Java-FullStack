package Assignment;

public class MoveZerosToEnd {
    static void main(String[] args) {
        int[] a={1,2,0,3,0,4,0,8,9,0,5,0,0,7};
        int j =0;
        int temp;

        for(int i=0;i<a.length;i++) {
            if (a[i] != 0) {
                temp = a[i];
                a[i] = a[j];
                a[j] = temp;
                j++;
            }

        }

        for(int i=0;i<a.length-1;i++)
        {
            System.out.println(a[i]);
        }
    }
}
