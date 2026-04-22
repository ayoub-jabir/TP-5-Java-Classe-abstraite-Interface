package Classe_abstraite;

public class TestAbonnements {

    public static void main(String[] args) {

        // 1 Tableau d'Abonnements 
        Abonnement[] abonnements = {
            new AbonnementVideo  ("Netflix+",  120, 4, true,  true),
            new AbonnementMusique("EFOTBOOL ", 80, 2, 25, true),
            new AbonnementJeux   ("FREE FIRE",  100, 2, 60, 50)
        };

        System.out.println(" INFOS ABONNEMENTS");
        for (Abonnement a : abonnements) {
            System.out.println("\n--- " + a.getNom() + " ---");
            a.afficherInfos();
            System.out.printf("Coût mensuel  : %.2f DH%n", a.calculerCoutMensuel());
            System.out.println("Score satisf. : " + a.calculerScoreSatisfaction());
        }

        //2 Tableau Reducible 
        Reducible[] reducibles = {
            new AbonnementVideo  ("Netflix+",    120, 4, true, true),
            new AbonnementMusique("Spotify ",  80, 2, 25, true)
        };

        System.out.println("\n TEST RÉDUCTIONS ");
        double[] pourcentages = {20, 50};

        for (Reducible r : reducibles) {
         
            Abonnement a = (Abonnement) r;
            System.out.println("\n--- " + a.getNom() + " ---");
            System.out.printf("Coût initial  : %.2f DH%n", a.calculerCoutMensuel());

            for (double p : pourcentages) {
                if (r.estEligibleReduction(p)) {
                    System.out.printf("Réduction %2.0f%% : %.2f DH%n", p, r.appliquerReduction(p));
                } else {
                    System.out.printf("Réduction %2.0f%% : REFUSÉE (max 30%%)%n", p);
                }
            }
        }
    }
}
