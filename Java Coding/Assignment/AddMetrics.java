package Assignment;

public class AddMetrics {
    static void main(String[] args) {
        int[][] a = {{2, 3}, {5, 6}};
        int[][] b = {{4, 6}, {7, 8}};

        int[][] sum = new int[2][3];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b.length; j++) {
                sum[i][j] = a[i][j] + b[i][j];
                System.out.println(sum[i][j]+"");
            }
            System.out.println();
        }

    }
}
