package smartBanke;

public class CompteEpargne extends Compte {
    private double tauxInteret;
    
    public CompteEpargne(String numero, String titulaire, double solde, double tauxInteret) {
        super(numero, titulaire, solde);
        this.tauxInteret = tauxInteret;
    }
    
    public double getTauxInteret() {
        return tauxInteret;
    }
    
    public void setTauxInteret(double tauxInteret) {
        this.tauxInteret = tauxInteret;
    }
    
    public void calculerInteret() {
        double interets = solde * tauxInteret / 100;
        solde += interets;
        System.out.println("Intérêts de " + interets + " € ajoutés au solde");
    }
    
    @Override
    public void retirer(double montant) {
        if (montant > 0 && solde >= montant) {
            solde -= montant;
            System.out.println("Retrait de " + montant + " € effectué");
        } else {
            System.out.println("Retrait impossible : solde insuffisant ou montant invalide");
        }
    }
}
