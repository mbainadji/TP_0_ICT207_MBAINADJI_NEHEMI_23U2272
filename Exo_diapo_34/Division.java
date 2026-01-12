//l'editeur met automatiqument cette ligne lorsque
// je cree des class dans les packages du meme package superieur(TP_0_...2128)
package TP_0_ICT207_MBAINADJI_NEHEMI_23U2272.Exo_diapo_34;

public class Division {
    //1. Metohode d'instance :
    public void diviser(double a, double b){
        if (b != 0){
            System.out.printf("%.2f / %.2f = %.3f",a,b,(a/b));
        }else {
            System.out.println("Erreur division par 0 impossible.");
        }
    }
    //2. Methode de classe
    public static void diviser_staic (double a, double b){
        if (b != 0){
            System.out.println(a+" / "+b+" = "+(a/b));
        }else {
            System.out.println("Erreur, division par 0 impossible.");
        }
    }
}
