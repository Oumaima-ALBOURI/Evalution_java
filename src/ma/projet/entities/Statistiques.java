package ma.projet.entities;


public class Statistiques {
    public static double moyenne(double... valeurs) {
        double somme = 0;

        for (double v : valeurs) {
            somme += v;
        }
        return somme / valeurs.length;
    }
    public static double maximum(double[] valeurs) {
        double max = valeurs[0];

        for (int i = 1; i < valeurs.length; i++) {
            if (valeurs[i] > max) {
                max = valeurs[i];
            }
        }
         return max;
    }
    public static double[] sommeLignes(double[][] matrice) {
        double[] sommes = new double[matrice.length];

        for (int i = 0; i < matrice.length; i++) {
            for (int j = 0; j < matrice[i].length; j++) {
                sommes[i] += matrice[i][j];
            }
        }

        return sommes;
    }
    public static double maxSubarraySum(double[] valeurs) {
        double maxActuel = valeurs[0];
        double maxGlobal = valeurs[0];
        for (int i = 1; i < valeurs.length; i++) {

            maxActuel = Math.max(valeurs[i],
                                 maxActuel + valeurs[i]);

            maxGlobal = Math.max(maxGlobal, maxActuel);
        }

        return maxGlobal;
    }
}
