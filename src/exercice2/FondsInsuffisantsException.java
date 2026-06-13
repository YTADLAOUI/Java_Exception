package exercice2;

class FondsInsuffisantsException extends Exception {
    public FondsInsuffisantsException(String message) {
        super(message);
    }
}

class CompteInexistantException extends Exception {
    public CompteInexistantException(String message) {
        super(message);
    }
}

class CompteBancaire {

    protected int numeroCompte;
    protected double solde;
    protected String nomTitulaire;

    public CompteBancaire(int numeroCompte, double solde, String nomTitulaire) {
        this.numeroCompte = numeroCompte;
        this.solde = solde;
        this.nomTitulaire = nomTitulaire;
    }

    public void depotArgent(double montant) {
        solde += montant;
    }

    public void retraitArgent(double montant)
            throws FondsInsuffisantsException {

        if (montant > solde) {
            throw new FondsInsuffisantsException(
                    "Fonds insuffisants."
            );
        }

        solde -= montant;
    }

    public void transfertArgent(CompteBancaire destinataire,
                                 double montant)
            throws FondsInsuffisantsException,
                   CompteInexistantException {

        if (destinataire == null) {
            throw new CompteInexistantException(
                    "Compte destinataire inexistant."
            );
        }

        retraitArgent(montant);
        destinataire.depotArgent(montant);
    }

    public void afficherSolde() {
        System.out.println(
                nomTitulaire +
                " | Compte : " + numeroCompte +
                " | Solde : " + solde + " DH"
        );
    }
}

class CompteCourant extends CompteBancaire {

    private double decouvertAutorise;

    public CompteCourant(int numeroCompte,
                          double solde,
                          String nomTitulaire,
                          double decouvertAutorise) {

        super(numeroCompte, solde, nomTitulaire);
        this.decouvertAutorise = decouvertAutorise;
    }

    @Override
    public void retraitArgent(double montant)
            throws FondsInsuffisantsException {

        if (solde - montant < -decouvertAutorise) {
            throw new FondsInsuffisantsException(
                    "Découvert autorisé dépassé."
            );
        }

        solde -= montant;
    }
}

class CompteEpargne extends CompteBancaire {

    private double tauxInteret;

    public CompteEpargne(int numeroCompte,
                          double solde,
                          String nomTitulaire,
                          double tauxInteret) {

        super(numeroCompte, solde, nomTitulaire);
        this.tauxInteret = tauxInteret;
    }

    public void genererInterets() {
        solde += solde * tauxInteret;
    }
}