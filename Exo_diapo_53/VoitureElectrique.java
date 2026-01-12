//l'editeur met automatiqument cette ligne lorsque
// je cree des class dans les packages du meme package superieur(TP_0_...2128)
package TP_0_ICT207_MBAINADJI_NEHEMI_23U2272.Exo_diapo_53;

public class VoitureElectrique extends Voiture  {
    // attribu specfique à une voiture electrique
    private String typeChargeur;

    //constructeur
    public VoitureElectrique(String nom, int puissance, boolean estDemarre, double vitesse, String typeChargeur){
        super(nom, puissance, estDemarre, vitesse);
        this.typeChargeur = typeChargeur;
    }
    @Override // override icic c'est l,element qui indique au comîlateur de faire une verification sur la syntaxe
    // de ma methode qu'on va ecrire en bas vue qu'on  s'apprete a ecraser le aficher de Voiture
    public void afficher(){
        // on appelle l'affichage de base :
        super.afficher();
        // on ajjoute notre modification :
        System.out.printf("Type de chargeur = %s",typeChargeur);
    }
}
