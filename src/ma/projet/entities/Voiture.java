package ma.projet.entities;



public class Voiture extends Vehicule {
	
	private int nbPlaces;
	public Voiture(String immatriculation, String marque, double tarifJournalier,boolean disponible, int nbPlaces) {
		super(immatriculation, marque, tarifJournalier, disponible);
		this.nbPlaces=nbPlaces;
	}
	@Override
	public double calculeCout(int nbJours) {
		 if (nbPlaces <= 5) {
	            return tarifJournalier * nbJours;
	        } else {
	            return (tarifJournalier + 50) * nbJours;
	        }
	}
	

}

