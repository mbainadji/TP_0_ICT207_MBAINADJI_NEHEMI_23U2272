package TP_0_ICT207_MBAINADJI_NEHEMI_23U2272.Exo_diapo_56;

public class voitureElectrique extends Voiture{
    private String typeChargeur;
    public voitureElectrique(String nom, int puissance, String typeChargeur){
        super(nom, puissance);
        this.typeChargeur = typeChargeur;
    }
    @Override
    public void afficher(){
        // on affiche avec la methode mere (nom + puissance)
        super.afficher();
        // on ajoute les aspects specifiques
        System.out.println("Type : Electrique");
        System.out.println("Chargeur = "+typeChargeur);
    }
}
