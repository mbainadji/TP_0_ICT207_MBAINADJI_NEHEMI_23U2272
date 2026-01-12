//l'editeur met automatiqument cette ligne lorsque
// je cree des class dans les packages du meme package superieur(TP_0_...2128)
package TP_0_ICT207_MBAINADJI_NEHEMI_23U2272.Exo_diapo_22_24;

public class Point {
    double x,y;
    Point(double x,double y){
//        Constructeur avec parametre pour les valeurs entrées.
        this.x=x;
        this.y=y;
    }
    // contructeur de duplication
    Point(Point P){
        this.x = P.x;
        this.y = P.y;
    }
//    Constructeur par defaut, avec la position au centre (0,0)
    Point(){
        x=0;
        y=0;
    }
    //methode d,aaffichage
    void afficher(){
        System.out.printf("(%f, %f)",this.x,this.y);
    }
    // calcul de la distance
    double distance (Point P){
        return  Math.sqrt((this.x-P.x)*(this.x-P.x)+(this.y-P.y)*(this.y-P.y));
    }
//    Methode de deplaceemtn
    void deplcer(double dx, double dy){
        //la position actuele est incrementé de la valeur de deplacement
        x=x+dx;
        y=y+dy;
    }
}
