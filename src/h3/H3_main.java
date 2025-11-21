package h3;

public class H3_main {
    public static void main(String[] args) {

        int[][] einheiten = new int[2][15];
        int[] werte = {
                50000, 20000, 10000, 5000, 2000,
                1000, 500, 200, 100, 50,
                20, 10, 5, 2, 1};
        for (int i = 0; i < 15; i++) {
            einheiten[0][i] = werte[i];
            einheiten[1][i] = 0;
        }
        int input = 32845;
        int rest = input;
        for (int i = 0; i < 15; i++) {
            while (rest >= einheiten[0][i]) {
                rest -= einheiten[0][i];
                einheiten[1][i]++;
            }
        }

        // Ausgabe
        System.out.println("Betrag (Cent): " + input);
        System.out.println("Werte");
        for (int i = 0; i < 15; i++) {
            System.out.println(einheiten[0][i] + "ist " + einheiten[1][i]);
        }

        System.out.println("Rest = " + rest);
    }
}




