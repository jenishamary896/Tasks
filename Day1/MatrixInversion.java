import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[][] arr = new double[2][2];

        // Input
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                arr[i][j] = sc.nextDouble();
            }
        }

        // Determinant
        double det = arr[0][0] * arr[1][1]
                   - arr[0][1] * arr[1][0];

        if (det == 0) {
            System.out.println("Inverse does not exist");
        } else {

            // Inverse logic
            double[][] inv = new double[2][2];

            inv[0][0] = arr[1][1] / det;
            inv[0][1] = -arr[0][1] / det;
            inv[1][0] = -arr[1][0] / det;
            inv[1][1] = arr[0][0] / det;

            // Output
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    System.out.print(inv[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
}
