//l'editeur met automatiqument cette ligne lorsque
// je cree des class dans les packages du meme package superieur(TP_0_...2128)
package TP_0_ICT207_MBAINADJI_NEHEMI_23U2272.Exo_diapo_56;

public class Voiture {
    protected String nom;
    protected int puissance;

    public Voiture(String nom, int puissance){
        this.nom = nom;
        this.puissance = puissance;
    }
    public void afficher(){
        System.out.printf("Voiture : %s (%d CV)",nom, puissance);
    }
}
