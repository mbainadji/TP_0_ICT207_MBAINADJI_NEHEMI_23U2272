//l'editeur met automatiqument cette ligne lorsque
// je cree des class dans les packages du meme package superieur(TP_0_...2128)
package TP_0_ICT207_MBAINADJI_NEHEMI_23U2272.Exo_diapo_34;

public class TestDivision  {
    public static void main (String[] args){
        double nb1 = 10.0;
        double nb2 = 2.0;
        // cas 1 utilisation de la methode d'instance :
        System.out.println("Test de la methode d'instance : ");
        Division d = new Division();
        d.diviser(nb1,nb2);

        // cas 2 utilisation de la methode static :
        System.out.println("\nTest statique : ");
        Division.diviser_staic(nb1,nb2);
        System.out.println("\n");
    }
}
