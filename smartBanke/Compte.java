package smartBanke;
public class Compte {
    protected String numero;
    protected String titulaire;
    protected double solde;
    
    // Constructeur paramétré
    
    public Compte(String numero, String titulaire, double solde) {
        this.numero = numero;
        this.titulaire = titulaire;
        this.solde = solde;
    }
    
    // Getters et Setters
    
    public String getNumero() {
        return numero;
    }
    
    public void setNumero(String numero) {
        this.numero = numero;
    }
    
    public String getTitulaire() {
        return titulaire;
    }
    
    public void setTitulaire(String titulaire) {
        this.titulaire = titulaire;
    }
    
    public double getSolde() {
        return solde;
    }
    
    public void setSolde(double solde) {
        this.solde = solde;
    }
    
    // Méthodes
    public void deposer(double montant) {
        if (montant > 0) {
            solde += montant;
            System.out.println("Dépôt de " + montant + " € effectué");
        } else {
            System.out.println("Montant de dépôt invalide");
        }
    }
    
    public void retirer(double montant) {
        if (montant > 0 && solde >= montant) {
            solde -= montant;
            System.out.println("Retrait de " + montant + " € effectué");
        } else {
            System.out.println("Solde insuffisant ou montant invalide");
        }
    }
    
    public void afficher() {
        System.out.println("Numéro : " + numero + ", Titulaire : " + titulaire + ", Solde : " + solde + " €");
    }
}