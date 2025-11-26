package dev.sekousow;

/**
 * @author Sékou Sallah Sow <sowsekou@hotmail.com>
 */
public class TestVehicule {
    public static void main(String[] args) {

        // Création d'une voiture
        Voiture voiture = new Voiture("Peugeot 3008", 32000, "SUV", 2020);

        // Création d'une moto
        Moto moto = new Moto("Yamaha MT-07", 7500, "Yamaha", 75);

        // Création d'un avion
        Avion avion = new Avion("Airbus A320", 98000000, "Air France", 890);

        // Test des sons
        System.out.println("\n Sons des véhicules");
        voiture.emettreSon();
        moto.emettreSon();
        avion.emettreSon();


        System.out.println("\n Informations des véhicules");
        voiture.afficherInformations();
        System.out.println();
        moto.afficherInformations();
        System.out.println();
        avion.afficherInformations();
    }
}
