//l'editeur met automatiqument cette ligne lorsque
// je cree des class dans les packages du meme package superieur(TP_0_...2128)
package TP_0_ICT207_MBAINADJI_NEHEMI_23U2272.Exo_diapo_53;

public class Voiture {
    // Attributs propre à ne voiure (proteges)
    protected String nom;
    protected int puissance;
    protected boolean estDemarre;
    protected double vitesse;

    // constructeur complet
    public Voiture(String nom, int puissance, boolean estDemarre, double vitesse){
        this.nom = nom;
        this.puissance = puissance;
        this.estDemarre = estDemarre;
        this.vitesse = vitesse;
    }
    // construteur par defaut
    public Voiture(){

    }

    //methodes
    public void demarrer(){
        this.estDemarre = true;
    }

    public void accelerer(double V){
        this.vitesse += V;
    }

    public void afficher(){
        System.out.printf("Voiture : %s , %d, %f \n",nom,puissance,vitesse);
    }
}
