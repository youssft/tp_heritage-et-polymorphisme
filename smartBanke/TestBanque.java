package smartBanke;

public class TestBanque {
    public static void main(String[] args) {
        // Tableau polymorphe
        Compte[] comptes = new Compte[4];
        
        // Initialisation du tableau
        comptes[0] = new CompteCourant("CP000", "Youssef ait touda", 1902, 500);
        comptes[1] = new CompteEpargne("CE88", "khalid td", 5000, 2.5);
        comptes[2] = new ComptePremium("CPm12", "abdo aidad", 100300, 20030);
        comptes[3] = new CompteCourant("Cp02", "hicham oua", -900, 2000);
        
        // Parcourir et tester les opérations
        System.out.println("=== TEST DES OPÉRATIONS BANCAIRES ===\n");
        
        for (int i = 0; i < comptes.length; i++) {
            System.out.println("--- Compte " + (i+1) + " ---");
            comptes[i].afficher();
            System.out.println();
            
            // Test dépôt
            System.out.println("Test dépôt de 100 € :");
            comptes[i].deposer(100);
            comptes[i].afficher();
            System.out.println();
            
            // Test retrait
            System.out.println("Test retrait de 500 € :");
            comptes[i].retirer(500);
            comptes[i].afficher();
            System.out.println("\n----------------------------------------\n");
        }
        
        // Filtrage par type - CompteEpargne uniquement
        System.out.println("=== FILTRAGE - UNIQUEMENT LES COMPTES ÉPARGNE ===\n");
        for (Compte compte : comptes) {
            if (compte instanceof CompteEpargne) {
                compte.afficher();
                System.out.println("---");
            }
        }
        
        // Test des intérêts pour CompteEpargne
        System.out.println("\n=== TEST INTÉRÊTS POUR COMPTE ÉPARGNE ===\n");
        for (Compte compte : comptes) {
            if (compte instanceof CompteEpargne) {
                CompteEpargne ce = (CompteEpargne) compte;
                System.out.println("Compte épargne trouvé :");
                ce.afficher();
                ce.calculerInteret();
                System.out.println("Après calcul des intérêts :");
                ce.afficher();
                System.out.println();
            }
        }
        
        // Analyse du downcasting
        System.out.println("\n=== ANALYSE DU DOWNCASTING ===\n");
        analyserDowncasting();
    }
    
    public static void analyserDowncasting() {
        System.out.println("Analyse de : Compte c = new CompteEpargne(...);");
        System.out.println("CompteCourant cc = (CompteCourant) c;\n");
        
        Compte c = new CompteEpargne("CE999", "Test User", 1000, 3.0);
        
        System.out.println("Objet créé : CompteEpargne référencé par Compte");
        System.out.println("Type réel de l'objet : " + c.getClass().getSimpleName());
        
        try {
            CompteCourant cc = (CompteCourant) c;
            System.out.println("Downcasting réussi !");
        } catch (ClassCastException e) {
            System.out.println("ERREUR : ClassCastException");
            System.out.println("Raison : On ne peut pas caster un CompteEpargne en CompteCourant");
            System.out.println("Explication : Le downcasting n'est possible que si l'objet réel est");
            System.out.println("du type cible ou d'un sous-type de celui-ci.");
        }
        
        System.out.println("\nBonne pratique avec instanceof :");
        if (c instanceof CompteEpargne) {
            CompteEpargne ce = (CompteEpargne) c;
            System.out.println("Downcasting réussi vers CompteEpargne");
            System.out.println("Taux d'intérêt : " + ce.getTauxInteret() + "%");
        }
    }
}