public class Livre extends Document {
    private String auteur;
    private String isbn;
    private int nombrePages;

    public Livre(String id, String titre, int anneePublication,
                 String auteur, String isbn, int nombrePages) {
        super(id, titre, anneePublication);
        this.auteur = auteur;
        this.isbn = isbn;
        this.nombrePages = nombrePages;
    }

    // Getters
    public String getAuteur() { return auteur; }
    public String getIsbn() { return isbn; }
    public int getNombrePages() { return nombrePages; }

    // Setters
    public void setAuteur(String auteur) { this.auteur = auteur; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setNombrePages(int nombrePages) { this.nombrePages = nombrePages; }

    @Override
    public String getType() { return "Livre"; }

    @Override
    public int getDureeEmpruntMax() { return 21; }  // 21 jours

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Auteur: " + auteur);
        System.out.println("ISBN: " + isbn);
        System.out.println("Nombre de pages: " + nombrePages);
        System.out.println("Durée max d'emprunt: " + getDureeEmpruntMax() + " jours");
    }
}