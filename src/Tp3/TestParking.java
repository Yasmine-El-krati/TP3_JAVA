package Tp3;

public class TestParking {

	public static void main(String[] args) {
		 Vehicule[] v = new Vehicule[4]; 
		 
		 v[0] = new Voiture("23B2930", "BMW", 4);
		 v[1] = new Voiture("23B2932", "Skoda", 4);
		 v[2] = new Moto("38A235", "Yamaha", true);
		 v[3] = new Camion("39B2394", "Volvo", 12.5);
		 
		 System.out.println("Tous les véhicules : ");
		 for (Vehicule vehicule : v) {
	            vehicule.stationner();
	            vehicule.afficher();
	            }

		 System.out.println("Voitures uniquement : ");
	        for (Vehicule vehicule : v) {
	            if (vehicule instanceof Voiture) {
	                vehicule.afficher();
	                }
	        }
	        
	        
	        
	        System.out.println("Test Downcasting : ");
	        
	        Vehicule x = new Moto("39T12934", "Yamaha", true);
	        if (x instanceof Voiture) {
	            Voiture v1 = (Voiture) x;
	            System.out.println("Downcasting réussi !");
	            v1.afficher();
	        } else {
	            System.out.println("Erreur : impossible de caster Moto en Voiture !");
	        }
	        
	        
	        
	        Vehicule y = new Voiture("33E44", "Toyota", 4);
	        
	        if (y instanceof Voiture) {
	            Voiture v2 = (Voiture) y;
	            System.out.println("Downcasting réussi !");
	            v2.afficher();
	        }
		 
}
}