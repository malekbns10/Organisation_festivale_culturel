package festivale_culturelle;

public class presentation {
    private String titre;
    private double tarif;
    private String duree;
    private String date;

    protected presentation(String titre, String duree, String date, double tarif) {
        this.titre = titre;
        this.duree = duree;
        this.date = date;
        setTarif(tarif);
    }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getDuree() { return duree; }
    public void setDuree(String duree) { this.duree = duree; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public double getTarif() { return tarif; }
    public void setTarif(double tarif) {
        if (tarif < 0) throw new IllegalArgumentException("Le tarif doit etre positif.");
        this.tarif = tarif;
    }


    @Override
    public String toString() {
        return tarif + " " + titre + " " + duree + " " + date;
    }
}
