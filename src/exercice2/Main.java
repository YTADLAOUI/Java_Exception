package exercice2;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<CompteBancaire> comptes = new ArrayList<>();

        CompteCourant cc1 =
                new CompteCourant(12, 5000, "Tata", 500);

        CompteCourant cc2 =
                new CompteCourant(13, 2000, "Toto", 600);

        CompteEpargne ce1 =
                new CompteEpargne(11, 1500, "Momo", 0.02);

        comptes.add(cc1);
        comptes.add(cc2);
        comptes.add(ce1);

        try {

            System.out.println("=== Dépôt ===");
            cc1.depotArgent(200);
            cc1.afficherSolde();

            System.out.println("\n=== Retrait ===");
            cc2.retraitArgent(2300);
            cc2.afficherSolde();

            System.out.println("\n=== Transfert ===");
            cc1.transfertArgent(cc2, 300);

            cc1.afficherSolde();
            cc2.afficherSolde();

            System.out.println("\n=== Intérêts ===");
            ce1.genererInterets();
            ce1.afficherSolde();

            System.out.println("\n=== Suppression d'un compte ===");
            comptes.remove(cc2);

            System.out.println("Nombre de comptes : "
                    + comptes.size());

        } catch (FondsInsuffisantsException
                 | CompteInexistantException e) {

            System.out.println("Erreur : "
                    + e.getMessage());
        }
    }
}