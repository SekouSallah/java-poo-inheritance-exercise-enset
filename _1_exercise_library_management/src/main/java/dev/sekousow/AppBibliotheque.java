package dev.sekousow;

/**
 * @author Sékou Sallah Sow <sowsekou@hotmail.com>
 */
public class AppBibliotheque {

    public static void main(String[] args) {

        Adherent adherent = new Adherent("Sow", "Sekou", "sekou@mail.com", "77778888", 25, 101);

        Auteur auteur = new Auteur("Camara", "Moussa", "moussa@mail.com", "66779900", 45, 201);

        Livre livre = new Livre(12345, "L’aventure Java", auteur);

        System.out.println("Informations Adhérent: ");
        System.out.println(adherent);

        System.out.println("\nInformations Livre");
        System.out.println(livre);
    }
}
