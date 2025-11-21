package p3;

public class P3_Main {
    public static void main(String[] args) {
        int [] [] A = {{1,2,3},{4,5,6},{7,8,9}};
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print((A[i][j] + 1)+ " ");
            }
            System.out.println();
        }

        int summe = 0;
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[i].length; j++) {
                summe += A[i][j];
            }
        }
        System.out.println("Summe "+summe);

        int [][] B = new int [A.length][A[0].length];
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[i].length; j++) {
                B[j] [2 - i] = A[i][j];
            }
        }
        for (int i = 0; i < B.length; i++) {
            for (int j = 0; j < B[i].length; j++) {
                System.out.print(B[i][j] + " ");
            }
            System.out.println();
        }
    }
}
