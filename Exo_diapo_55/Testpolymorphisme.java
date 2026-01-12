//l'editeur met automatiqument cette ligne lorsque
// je cree des class dans les packages du meme package superieur(TP_0_...2128)
package TP_0_ICT207_MBAINADJI_NEHEMI_23U2272.Exo_diapo_55;

public class Testpolymorphisme {
    public static void main(String[] args){
        //on cree un tableau capable de cotenir 3 vehicules
        Vehicule[] mesVehicules = new Vehicule[3];
        // on rempli le tableaau avec des objets differents
        mesVehicules[0] = new Train();
        mesVehicules[1] = new Voiture();
        mesVehicules[2] = new Bateau();
        System.out.println("On demande à diffrents vihicules de dedeplacer : ");
        for (Vehicule v : mesVehicules){
            v.seDeplacer();
            //ca va appleer respectivement la methode du train, de la voiture, et enin du bateau
        }
        System.out.println("\n");
    }
}
