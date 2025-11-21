package h2;

public class H2_main {
    public static void main(String[] args) {
        int n = 123456;
        int digits = 0;
        int[] a = new int[9];
        int temp = n;

         do {
             digits++;
             temp = temp / 10;
         }
         while (temp > 0);
                int index = 8;
                temp = n;
                while (temp > 0) {
                    int digit = temp % 10;
                    a[index] = digit;
                    index--;
                    temp = temp / 10;
                }
                for (int i = 0; i < a.length; i++) {
                    System.out.print(a[i] + " ");
                }
            }
        }

