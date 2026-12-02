package ma.projet.entities;

public class Camion extends Vehicule {
	
	private int chargeMaximale;
	public Camion(String immatriculation, String marque, double tarifJournalier,boolean disponible,int chargeMaximale) {
		super(immatriculation, marque, tarifJournalier, disponible);
		this.chargeMaximale = chargeMaximale;
	}
	public double calculeCout(int nbJours) {
		 if ( chargeMaximale <= 5) {
	            return tarifJournalier * nbJours;
	        } else {
	            return (tarifJournalier + 100) * nbJours;
	        }
	}
	
	

}