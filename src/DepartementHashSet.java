import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;

public class DepartementHashSet implements IDepartement<Departement> {

    private HashSet<Departement> departements;

    public DepartementHashSet() {
        this.departements = new HashSet<>();
    }

    @Override
    public void ajouterDepartement(Departement t) {
        departements.add(t);
    }

    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        for (Departement d : departements) {
            if (d.getNomDepartement().equals(nomDepartement)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherDepartement(Departement t) {
        return departements.contains(t);
    }

    @Override
    public void supprimerDepartement(Departement t) {
        departements.remove(t);
    }

    @Override
    public void afficherDepartements() {
        if (departements.isEmpty()) {
            System.out.println("Aucun département à afficher.");
            return;
        }
        for (Departement d : departements) {
            System.out.println(d);
        }
    }

    @Override
    public void trierDepartementsParId() {
        List<Departement> liste = new ArrayList<>(departements);
        Collections.sort(liste, new Comparator<Departement>() {
            @Override
            public int compare(Departement d1, Departement d2) {
                return Integer.compare(d1.getId(), d2.getId());
            }
        });
        // Réaffecter le HashSet trié (ou simplement afficher)
        departements = new HashSet<>(liste);
        for (Departement d : liste) {
            System.out.println(d);
        }
    }

    @Override
    public void trierDepartementsParNomEtNombreEmployes() {
        List<Departement> liste = new ArrayList<>(departements);
        Collections.sort(liste, new Comparator<Departement>() {
            @Override
            public int compare(Departement d1, Departement d2) {
                int cmpNom = d1.getNomDepartement().compareTo(d2.getNomDepartement());
                if (cmpNom != 0) {
                    return cmpNom;
                }
                return Integer.compare(d1.getNombreEmployes(), d2.getNombreEmployes());
            }
        });
        departements = new HashSet<>(liste);
        for (Departement d : liste) {
            System.out.println(d);
        }
    }
}