package festivale_culturelle;

public class Atelier extends presentation {
    private String theme;
    private int maxParticipants;

    public Atelier(String titre, String duree, String date, double tarif,
                   String theme, int maxParticipants) {
        super(titre, duree, date, tarif);
        this.theme = theme;
        setMaxParticipants(maxParticipants);
    }

    public String getTheme() { return theme; }
    public void setTheme(String theme) { this.theme = theme; }
    public int getMaxParticipants() { return maxParticipants; }
    public void setMaxParticipants(int maxParticipants) {
        if (maxParticipants <= 0) throw new IllegalArgumentException("Le nombre doit etre positif.");
        this.maxParticipants = maxParticipants;
    }

    @Override
    public String toString() {
        return "Atelier : " + super.toString() + " " + theme + " " + maxParticipants;
    }
}
