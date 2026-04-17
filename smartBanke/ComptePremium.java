package smartBanke;

public class ComptePremium extends Compte {
    private double plafondRetrait;
    
    public ComptePremium(String numero, String titulaire, double solde, double plafondRetrait) {
        super(numero, titulaire, solde);
        this.plafondRetrait = plafondRetrait;
    }
    
    public double getPlafondRetrait() {
        return plafondRetrait;
    }
    
    public void setPlafondRetrait(double plafondRetrait) {
        this.plafondRetrait = plafondRetrait;
    }
    
    @Override
    public void retirer(double montant) {
        if (montant > 0) {
            if (montant <= plafondRetrait) {
                if (solde >= montant) {
                    solde -= montant;
                    System.out.println("Retrait de " + montant + " € effectué");
                } else {
                    System.out.println("Retrait impossible : solde insuffisant");
                }
            } else {
                System.out.println("Retrait refusé : montant (" + montant + " €) dépasse le plafond de " + plafondRetrait + " €");
            }
        } else {
            System.out.println("Montant de retrait invalide");
        }
    }
}