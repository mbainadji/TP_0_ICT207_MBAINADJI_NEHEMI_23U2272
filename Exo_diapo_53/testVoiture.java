//l'editeur met automatiqument cette ligne lorsque
// je cree des class dans les packages du meme package superieur(TP_0_...2128)
package TP_0_ICT207_MBAINADJI_NEHEMI_23U2272.Exo_diapo_53;

public class testVoiture {
    public static void main(String[] args){
        VoitureElectrique maVoiture = new VoitureElectrique("Tesla",500, false, 0, "fastcharger");
        System.out.println("========Test affichage de la voiture========");
        maVoiture.afficher();

        System.out.println("\n========Test de l'heritage========");
        maVoiture.accelerer(100);
        maVoiture.afficher();
        System.out.println("\n");
    }
}
