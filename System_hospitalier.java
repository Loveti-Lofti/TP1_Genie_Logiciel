package tp_git;

import java.util.ArrayList;
import java.util.List;

public class System_hospitalier {

    private List<Requête> listRequetes;

    public System_hospitalier(List<Requête> listRequetes) {
        super();
        this.listRequetes = listRequetes;
    }

    public System_hospitalier() {
        super();
        listRequetes = new ArrayList<>();
    }

    public List<Requête> getListRequetes() {
        return listRequetes;
    }

    public void setListRequetes(List<Requête> listRequetes) {
        this.listRequetes = listRequetes;
    }

    public void recevoirRequete(Requête requete) {
        listRequetes.add(requete);
        String analyse =  analyserRequete(requete);
        String comparaisonDonnees = comparerDonnes();
        System.out.println(analyse);
        System.out.println(comparaisonDonnees);
    }


    public String analyserRequete(Requete requete) {
        // Étape 4: Ajout de texte décrivant le fonctionnement 
        String analyse = "Analyse des symptômes du patient : " + requete.getSymptomes();
        System.out.println("Le système analyse la requête du patient...");
        return "requête analysée";
    }

    public String comparerDonnees(Requête requête) {
        // Étape 4: Ajout de texte décrivant le fonctionnement 
        String resultat = "Comparaison des symptômes avec la base de données hospitalière effectuée.";
        System.out.println("Recherche de correspondances en cours...");
        return "Cluster trouvé";
    }



}
