package exercice1;

/*
    Exception personnalisée qui mémorise
    la valeur négative ayant provoqué l'erreur.
*/
class NombreNegatifException extends Exception {

    private int valeurErronee;

    public NombreNegatifException(String message, int valeurErronee) {
        super(message);
        this.valeurErronee = valeurErronee;
    }

    public int getValeurErronee() {
        return valeurErronee;
    }
}

/*
    Classe représentant un entier naturel
    (positif ou nul).
*/
class EntierNaturel {

    private int val;

    // Constructeur
    public EntierNaturel(int val) throws NombreNegatifException {
        if (val < 0) {
            throw new NombreNegatifException(
                    "Le nombre doit être positif.",
                    val
            );
        }

        this.val = val;
    }

    // Accesseur en lecture
    public int getVal() {
        return val;
    }

    // Accesseur en écriture
    public void setVal(int val) throws NombreNegatifException {
        if (val < 0) {
            throw new NombreNegatifException(
                    "Le nombre doit être positif.",
                    val
            );
        }

        this.val = val;
    }

    // Décrémente de 1
    public int decrementer() throws NombreNegatifException {

        if (val - 1 < 0) {
            throw new NombreNegatifException(
                    "Impossible de décrémenter un entier naturel.",
                    val - 1
            );
        }

        return --val;
    }

    @Override
    public String toString() {
        return "Valeur : " + val;
    }
}

public class Main {

    public static void main(String[] args) {

        try {
            EntierNaturel e1 = new EntierNaturel(5);

            System.out.println(e1);

            e1.setVal(5);

            int count = e1.getVal();

            for (int i = 0; i <= count; i++) {
                System.out.println("Après décrémentation : "
                        + e1.decrementer());
            }

        } catch (NombreNegatifException e) {

            System.out.println("Erreur : " + e.getMessage());
            System.out.println("Valeur erronée : "
                    + e.getValeurErronee());
        }
    }
}