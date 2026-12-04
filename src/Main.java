public class Main {
    public static void main(String[] args) {
        DepartementHashSet gestion = new DepartementHashSet();

        // Ajout
        gestion.ajouterDepartement(new Departement(3, "Informatique", 25));
        gestion.ajouterDepartement(new Departement(1, "RH", 10));
        gestion.ajouterDepartement(new Departement(2, "Finance", 15));
        gestion.ajouterDepartement(new Departement(4, "Informatique", 8));
        // Doublon (même id + même nom) -> ne sera pas ajouté grâce à equals/hashCode
        gestion.ajouterDepartement(new Departement(1, "RH", 99));

        System.out.println("=== Liste des départements ===");
        gestion.afficherDepartements();

        System.out.println("\n=== Recherche par nom 'RH' ===");
        System.out.println(gestion.rechercherDepartement("RH"));

        System.out.println("\n=== Recherche par objet ===");
        System.out.println(gestion.rechercherDepartement(new Departement(2, "Finance", 15)));

        System.out.println("\n=== Tri par ID ===");
        gestion.trierDepartementsParId();

        System.out.println("\n=== Tri par nom puis nombre d'employés ===");
        gestion.trierDepartementsParNomEtNombreEmployes();

        System.out.println("\n=== Suppression du département Finance ===");
        gestion.supprimerDepartement(new Departement(2, "Finance", 15));
        gestion.afficherDepartements();
    }
}