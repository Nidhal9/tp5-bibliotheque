public class Main {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   SYSTÈME DE GESTION DE BIBLIOTHÈQUE");
        System.out.println("==========================================\n");

        // Créer la bibliothèque
        Bibliotheque biblio = new Bibliotheque("Bibliothèque Centrale", "123 Rue de la Paix, Paris");

        // === CRÉER DES DOCUMENTS ===
        System.out.println("--- AJOUT DES DOCUMENTS ---");
        Livre livre1 = new Livre("L001", "1984", 1949,
                "George Orwell", "978-0451524935", 328);
        Livre livre2 = new Livre("L002", "Le Petit Prince", 1943,
                "Antoine de Saint-Exupéry", "978-0156012195", 96);
        Livre livre3 = new Livre("L003", "Harry Potter à l'école des sorciers", 1997,
                "J.K. Rowling", "978-2070584628", 320);

        Magazine mag1 = new Magazine("M001", "Science & Vie", 2024, 1289, "Janvier");
        Magazine mag2 = new Magazine("M002", "National Geographic", 2024, 456, "Février");

        DVD dvd1 = new DVD("D001", "Inception", 2010, "Christopher Nolan", 148);
        DVD dvd2 = new DVD("D002", "Le Roi Lion", 1994, "Roger Allers", 88);

        biblio.ajouterDocument(livre1);
        biblio.ajouterDocument(livre2);
        biblio.ajouterDocument(livre3);
        biblio.ajouterDocument(mag1);
        biblio.ajouterDocument(mag2);
        biblio.ajouterDocument(dvd1);
        biblio.ajouterDocument(dvd2);

        // === CRÉER DES MEMBRES ===
        System.out.println("\n--- AJOUT DES MEMBRES ---");
        Membre membre1 = new Membre("M001", "Dupont", "Jean",
                "jean.dupont@email.com", "0612345678");
        Membre membre2 = new Membre("M002", "Martin", "Sophie",
                "sophie.martin@email.com", "0698765432");
        Membre membre3 = new Membre("M003", "Bernard", "Lucas",
                "lucas.bernard@email.com", "0654321987");

        biblio.ajouterMembre(membre1);
        biblio.ajouterMembre(membre2);
        biblio.ajouterMembre(membre3);

        // === TEST DU POLYMORPHISME ===
        System.out.println("\n=== 🎯 TEST DU POLYMORPHISME ===");
        System.out.println("\n--- Affichage d'un Livre ---");
        livre1.afficherInfos();
        System.out.println("\n--- Affichage d'un Magazine ---");
        mag1.afficherInfos();
        System.out.println("\n--- Affichage d'un DVD ---");
        dvd1.afficherInfos();

        // === GESTION DES EMPRUNTS ===
        System.out.println("\n--- 📖 GESTION DES EMPRUNTS ---");
        biblio.emprunterDocument("M001", "L001");  // Jean emprunte 1984
        biblio.emprunterDocument("M001", "D001");  // Jean emprunte Inception
        biblio.emprunterDocument("M002", "L002");  // Sophie emprunte Le Petit Prince
        biblio.emprunterDocument("M003", "L003");  // Lucas emprunte Harry Potter

        // Tentative d'emprunt d'un livre déjà emprunté
        System.out.println("\n--- Tentative d'emprunt d'un livre déjà emprunté ---");
        biblio.emprunterDocument("M002", "L001");  // Sophie essaie d'emprunter 1984 (déjà emprunté)

        // === AFFICHER LES STATISTIQUES ===
        biblio.afficherStatistiques();

        // === AFFICHER LE CATALOGUE ===
        biblio.afficherCatalogue();

        // === AFFICHER LES INFOS D'UN MEMBRE ===
        System.out.println();
        membre1.afficherInfos();

        // === RETOUR DE DOCUMENTS ===
        System.out.println("\n--- 🔄 RETOUR DE DOCUMENTS ---");
        // Simulation : on a besoin de l'ID d'emprunt
        // Normalement, on stockerait l'ID retourné par emprunterDocument()
        System.out.println("ℹ️  Pour retourner un document, utilisez l'ID d'emprunt.");
        System.out.println("ℹ️  Exemple: biblio.retournerDocument(\"EMP0001\")");

        System.out.println("\n==========================================");
        System.out.println("   ✅ PROGRAMME TERMINÉ AVEC SUCCÈS !");
        System.out.println("==========================================");
    }
}