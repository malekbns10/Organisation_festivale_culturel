
package festivale_culturelle;

public class Spectacle extends presentation {
    private String nomArtiste;
    private int capacite;

    public Spectacle(String titre, String duree, String date, double tarif,
                     String nomArtiste, int capacite) {
        super(titre, duree, date, tarif);   // toujours en 1re ligne
        this.nomArtiste = nomArtiste;
        setCapacite(capacite);
    }

    public String getNomArtiste() { return nomArtiste; }
    public void setNomArtiste(String nomArtiste) { this.nomArtiste = nomArtiste; }
    public int getCapacite() { return capacite; }
    public void setCapacite(int capacite) {
        if (capacite <= 0) throw new IllegalArgumentException("La capacite doit etre positive.");
        this.capacite = capacite;
    }

    @Override
    public String toString() {
        return "Spectacle : " + super.toString() + " " + nomArtiste + " " + capacite;
    }
}
