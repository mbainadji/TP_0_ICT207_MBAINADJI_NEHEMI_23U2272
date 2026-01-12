//l'editeur met automatiqument cette ligne lorsque
// je cree des class dans les packages du meme package superieur(TP_0_...2128)
package TP_0_ICT207_MBAINADJI_NEHEMI_23U2272.Exo_diapo_56;

public class testPolymorphismeV2 {
    public static void main(String[] args){
        Voiture[] garage = new Voiture[2];
        garage[0] = new voitureCarburant("Ford Mustang",450,"Essence");
        garage[1] = new voitureElectrique("Tesla",300,"Super chargeur");
        System.out.println("==========Visite du garage==========");
        for (Voiture v : garage){
            // grace aux precedentes methodes d,affichaage, on peur juste appler afficher
            // et les elements vont s,adapter selon leurs affichage
            v.afficher();
            System.out.println("\n==============================");
        }
    }
}
