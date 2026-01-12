package TP_0_ICT207_MBAINADJI_NEHEMI_23U2272.Exo_diapo_56;

public class voitureCarburant extends Voiture{
        private String typeCarburant;
        public voitureCarburant(String nom, int puissance, String typeCarburant){
            super(nom, puissance);
            this.typeCarburant = typeCarburant;
        }
        @Override
        public void afficher(){
            super.afficher();
            System.out.println("Type : Voiture Carburant");
            System.out.println("Type de carburant : "+typeCarburant);
        }
}
