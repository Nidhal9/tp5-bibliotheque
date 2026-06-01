import java.util.ArrayList;

public class Bibliotheque {
    private String nom;
    private String adresse;
    private ArrayList<Document> catalogue;
    private ArrayList<Membre> membres;
    private ArrayList<Emprunt> emprunts;

    public Bibliotheque(String nom, String adresse) {
        this.nom = nom;
        this.adresse = adresse;
        this.catalogue = new ArrayList<>();
        this.membres = new ArrayList<>();
        this.emprunts = new ArrayList<>();
    }

    // Ajouter un document
    public void ajouterDocument(Document document) {
        catalogue.add(document);
        System.out.println("✅ Document ajouté: " + document.getTitre());
    }

    // Ajouter un membre
    public void ajouterMembre(Membre membre) {
        membres.add(membre);
        System.out.println("✅ Membre ajouté: " + membre.getNom() + " " + membre.getPrenom());
    }

    // Rechercher document par ID
    public Document rechercherDocumentParId(String idDocument) {
        for (Document doc : catalogue) {
            if (doc.getId().equals(idDocument)) {
                return doc;
            }
        }
        return null;
    }

    // Rechercher document par titre
    public Document rechercherDocumentParTitre(String titre) {
        for (Document doc : catalogue) {
            if (doc.getTitre().equalsIgnoreCase(titre)) {
                return doc;
            }
        }
        return null;
    }

    // Rechercher membre par ID
    public Membre rechercherMembre(String idMembre) {
        for (Membre m : membres) {
            if (m.getIdMembre().equals(idMembre)) {
                return m;
            }
        }
        return null;
    }

    // Emprunter un document
    public boolean emprunterDocument(String idMembre, String idDocument) {
        Membre membre = rechercherMembre(idMembre);
        Document document = rechercherDocumentParId(idDocument);

        if (membre == null) {
            System.out.println("❌ Membre non trouvé!");
            return false;
        }

        if (document == null) {
            System.out.println("❌ Document non trouvé!");
            return false;
        }

        if (document.isEstEmprunte()) {
            System.out.println("❌ Document déjà emprunté!");
            return false;
        }

        if (!membre.peutEmprunter()) {
            System.out.println("❌ Limite d'emprunts atteinte (max 5)!");
            return false;
        }

        Emprunt emprunt = new Emprunt(membre, document);
        emprunts.add(emprunt);
        membre.ajouterEmprunt(emprunt);
        document.setEstEmprunte(true);

        System.out.println("✅ Emprunt réussi! ID: " + emprunt.getIdEmprunt());
        return true;
    }

    // Retourner un document
    public boolean retournerDocument(String idEmprunt) {
        for (Emprunt emp : emprunts) {
            if (emp.getIdEmprunt().equals(idEmprunt)) {
                emp.effectuerRetour();
                emp.getMembre().retirerEmprunt(emp);
                System.out.println("✅ Retour effectué!");
                if (emp.getAmende() > 0) {
                    System.out.println("💰 Amende à payer: " + emp.getAmende() + "€");
                }
                return true;
            }
        }
        System.out.println("❌ Emprunt non trouvé!");
        return false;
    }

    // Afficher les statistiques
    public void afficherStatistiques() {
        System.out.println("\n=== 📊 STATISTIQUES DE LA BIBLIOTHÈQUE ===");
        System.out.println("🏛️  Bibliothèque: " + nom);
        System.out.println("📍 Adresse: " + adresse);
        System.out.println("📚 Documents au catalogue: " + catalogue.size());
        System.out.println("👥 Membres inscrits: " + membres.size());
        System.out.println("📖 Emprunts en cours: " + compterEmpruntsEnCours());

        int nbLivres = 0, nbMagazines = 0, nbDVDs = 0;
        for (Document d : catalogue) {
            if (d instanceof Livre) nbLivres++;
            else if (d instanceof Magazine) nbMagazines++;
            else if (d instanceof DVD) nbDVDs++;
        }
        System.out.println("\n📊 Répartition par type:");
        System.out.println("  📕 Livres: " + nbLivres);
        System.out.println("  📗 Magazines: " + nbMagazines);
        System.out.println("  📀 DVDs: " + nbDVDs);
    }

    private int compterEmpruntsEnCours() {
        int count = 0;
        for (Emprunt e : emprunts) {
            if (e.getDateRetourEffectif() == null) {
                count++;
            }
        }
        return count;
    }

    // Afficher tous les documents
    public void afficherCatalogue() {
        System.out.println("\n=== 📚 CATALOGUE COMPLET ===");
        for (Document d : catalogue) {
            System.out.println("  - " + d.getType() + " : " + d.getTitre() +
                    " (" + (d.isEstEmprunte() ? "Emprunté" : "Disponible") + ")");
        }
    }
}