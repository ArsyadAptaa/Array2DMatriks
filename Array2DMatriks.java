public class Array2DMatriks {
    public static void main(String[] args) {

        int[][] matrix_a = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 },
        };

        int[][] matrix_b = {
                { 9, 8, 7 },
                { 6, 5, 4 },
                { 3, 2, 1 },
        };

        System.out.println("Matriks A:");
        printArray(matrix_a);

        System.out.println("\nMatriks B:");
        printArray(matrix_b);

        int[][] matrix_c = tambahMatriks(matrix_a, matrix_b);

        System.out.println("\nHasil Penjumlahan (A + B):");
        printArray(matrix_c);
    }

    private static void printArray(int[][] dataArray) {
        int baris = dataArray.length;
        int kolom = dataArray[0].length;

        for (int i = 0; i < baris; i++) {
            System.out.print("[");
            for (int j = 0; j < kolom; j++) {
                System.out.print(dataArray[i][j]);
                if (j < (kolom - 1)) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }
    }

    private static int[][] tambahMatriks(int[][] a, int[][] b) {
        int baris = a.length;
        int kolom = a[0].length;
        int[][] hasil = new int[baris][kolom];

        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                hasil[i][j] = a[i][j] + b[i][j];
            }
        }
        return hasil;
    }
}