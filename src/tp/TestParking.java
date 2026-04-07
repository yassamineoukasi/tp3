package tp;

public class TestParking {
	 public static void main(String[] args) { 
        Vehicule[] v = new Vehicule[4];
        v[0] = new Voiture("123A5R", "hyondai", 4);
        v[1] = new Voiture("55BH6", "BMW", 2);
        v[2] = new Moto("HH568F", "toyota", true);
        v[3] = new Camion("KJ76Q", "jeep", 5000);
        
        for (Vehicule vehicule : v) {
            vehicule.stationner();
            vehicule.afficher();
            System.out.println(" ");
        }

        System.out.println("les voitures");
        for (Vehicule vehicule : v) {
            if (vehicule instanceof Voiture) {
                vehicule.afficher();
            }
        }
        
        Vehicule x = new Moto("11C22", "Yamaha", true);
        if(x instanceof Voiture) {
        	Voiture v1 = (Voiture) x;
        	System.out.println("Downcasting réussi !");
        }
    }
}
