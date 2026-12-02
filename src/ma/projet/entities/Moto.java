package ma.projet.entities;

import ma.projet.entities.Vehicule;
public  class Moto extends Vehicule {
	private int cylindree;
	public Moto(String immatriculation, String marque, double tarifJournalier,boolean disponible, int cylindree) {
		 super(immatriculation, marque, tarifJournalier,disponible);
		 this.cylindree = cylindree;
	}

	 

	 @Override
	 public double calculeCout(int nbJours) {
		
		double cout = tarifJournalier * nbJours;
        if (nbJours >= 5) {
            cout = cout * 0.90;
        }


		return cout;
	 }

}
