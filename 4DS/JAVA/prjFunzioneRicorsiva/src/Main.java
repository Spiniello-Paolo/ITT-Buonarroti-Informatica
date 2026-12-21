public class Main {
    public static void main(String[] args) {
        int[] v1 = {5, 8, 1, 9, 3, 7, 2};
        int[] v2 = {7, 1, 2, 3};

        System.out.println(verifica(v1, v2, v1.length, v2.length, 0, 0));
    }

    public static boolean verifica(int[] v1, int[] v2, int n1, int n2, int i, int j) {
        // caso errore
        if (i > n2 || j > n1 || i < 0 || j < 0 || n2 > n1) {
            throw new IllegalArgumentException("Errore nei parametri.");
        }

        // caso base
        if (i == n2) {
            System.out.println("Sono arrivato alla fine di v2, tutti i numeri di v2 sono presenti in v1");
            return true;
        }
        if (j == n1) {
            System.out.println("Sono arrivato alla fine di v1, non ho trovato nessun numero corrispondente a " + v2[i]);
            return false;
        }

        // caso ricorsivo
        if (v2[i] == v1[j]) {
            System.out.println("Ho trovato " + v2[i] + " in v1, controllo il prossimo elemento");
            return verifica(v1, v2, n1, n2, i + 1, 0);
        } else {
            System.out.println(v2[i] + " non trovato all'indice " + j + " di v1, verifico quello successivo.");
            return verifica(v1, v2, n1, n2, i, j + 1);
        }
    }
}