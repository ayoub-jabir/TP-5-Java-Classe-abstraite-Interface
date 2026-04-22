package Classe_abstraite;

public abstract class Abonnement {

    private String nom;
    private double prixBase;
    private int nbProfils;
    private static final double prix_default = 10000;

    public Abonnement(String nom, double prixBase, int nbProfils) {
        this.nom = nom;
        this.prixBase = (prixBase <= 0) ? prix_default : prixBase;
        this.nbProfils = (nbProfils <= 0) ? 1 : nbProfils;
    }

    // Getters
    public String getNom()      
      { return nom; }
    public double getPrixBase()  
      { return prixBase; }
    public int getNbProfils()   
      { return nbProfils; }

    // Setters
    public void setNom(String nom)            
      { this.nom = nom; }
    public void setPrixBase(double prixBase)  
     { this.prixBase = (prixBase <= 0) ? prix_default : prixBase; }
    public void setNbProfils(int nbProfils)    
      { this.nbProfils = (nbProfils <= 0) ? 1 : nbProfils; }

    public boolean estPartageFamilial() {
        return nbProfils >= 3;
    }

    public void afficherInfos() {
        System.out.println("Nom : " + nom);
        System.out.println("Prix de base: " + prixBase + " DH");
        System.out.println("Nb profils : " + nbProfils);
        System.out.println("Partage fam. : " + estPartageFamilial());
    }

    // Méthodes abstraites
    public abstract double calculerCoutMensuel();
    public abstract int    calculerScoreSatisfaction();
}
