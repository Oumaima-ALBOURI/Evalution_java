package ma.projet.entities;

public class Location   {
	private int id ;
	private Client client ;
	private Vehicule vehicule ;
	private int nbJours;
	public Location(int id, Client client, Vehicule vehicule, int nbJours) {
		super();
		this.id = id;
		this.client = client;
		this.vehicule = vehicule;
		this.nbJours = nbJours;
	}
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public Client getClient() {
		return client;
	}
	
	public void setClient(Client client) {
		this.client = client;
	}
	
	public Vehicule getVehicule() {
		return vehicule;
	}
	
	public void setVehicule(Vehicule vehicule) {
		this.vehicule = vehicule;
	}
	
	public int getNbJours() {
		return nbJours;
	}

	public void setNbJours(int nbJours) {
		this.nbJours = nbJours;
	}

	@Override
	public String toString() {
		return "Location [id=" + id + ", client=" + client + ", vehicule=" + vehicule + ", nbJours=" + nbJours + "]";
	}
	

}
