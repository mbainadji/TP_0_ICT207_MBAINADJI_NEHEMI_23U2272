//l'editeur met automatiqument cette ligne lorsque
// je cree des class dans les packages du meme package superieur(TP_0_...2128)
package TP_0_ICT207_MBAINADJI_NEHEMI_23U2272.Exo_diapo_22_24;
//5. Ecriture de la class TestPoint
public class TestPoint {
    //1. Modification du constructeur
    //2. Ajout du constructeur de duplication
    //3. Ajout de la methode d'affichage
    //4. ajout de la methode de calcul de la distance
    public static void main(String[] agrs){
        Point p1 = new Point(3,1);
        Point p2 = new Point(3,5);
        Point p3 = new Point(5,4);
        System.out.printf("p2 : %.2f, %.2f",p2.x,p2.y);
        p3.afficher();
        System.out.println(p1.distance(p2));
        p3.deplcer(-5,-2);
        p3.afficher();
        System.out.println("\n");
    }
}
