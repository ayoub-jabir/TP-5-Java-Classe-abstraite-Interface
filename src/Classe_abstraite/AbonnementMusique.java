package Classe_abstraite;


public class AbonnementMusique extends Abonnement implements Reducible {

    private int     nbPlaylists;
    private boolean optionOffline;

    public AbonnementMusique(String nom, double prixBase, int nbProfils,
                             int nbPlaylists, boolean optionOffline) {
        super(nom, prixBase, nbProfils);
        this.nbPlaylists   = nbPlaylists;
        this.optionOffline = optionOffline;
    }

    public int     getNbPlaylists()            { return nbPlaylists; }
    public boolean isOptionOffline()           { return optionOffline; }
    public void setNbPlaylists(int n)          { this.nbPlaylists = n; }
    public void setOptionOffline(boolean off)  { this.optionOffline = off; }

    @Override
    public double calculerCoutMensuel() {
        double cout = getPrixBase();
        if (optionOffline) cout += 15;
        return cout;
    }

    @Override
    public int calculerScoreSatisfaction() {
        int score = 50;
        if (nbPlaylists > 20)     score += 20;
        if (optionOffline)        score += 20;
        if (getNbProfils() > 1)   score += 10;
        return Math.min(score, 100);
    }

    @Override
    public double appliquerReduction(double pourcentage) {
        if (!estEligibleReduction(pourcentage)) {
            System.out.println("Réduction refusée (> 30%)");
            return calculerCoutMensuel();
        }
        return calculerCoutMensuel() * (1 - pourcentage / 100);
    }

    @Override
    public boolean estEligibleReduction(double pourcentage) {
        return pourcentage <= 30;
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Nb playlists  : " + nbPlaylists);
        System.out.println("Option offline: " + optionOffline);
    }
}
