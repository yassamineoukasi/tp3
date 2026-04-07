package tp;

public class Camion extends Vehicule {
	private double chargeMax;
	public Camion(String matricue , String marque , double chargeMax) {
		super(matricue, marque);
		this.chargeMax = chargeMax;
	}
	
	public void stationner() {
		System.out.println("le camion se gare dans une zone pour vehicule lourds");
	}
	public void afficher() {
		super.afficher();
		System.out.println("charge maximale:" + chargeMax);
	}

}
