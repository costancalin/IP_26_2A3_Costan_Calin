public class Activitate {
    private String denumire;
    private int durata;
    private String sala;

    public Activitate(String denumire, int durata, String sala) {
        this.denumire = denumire;
        this.durata = durata;
        this.sala = sala;
    }
    public Activitate() {
        this("Necunoscut", 1, "403");
    }

    public String getDenumire() { 
        return denumire; 
    }
    public void setDenumire(String denumire) { 
        this.denumire = denumire; 
    }

    public int getDurata() { 
        return durata; 
    }
    public void setDurata(int durata) { 
        this.durata = durata; 
    }

    public String getSala() { 
        return sala; 
    }
    public void setSala(String sala) { 
        this.sala = sala; 
    }

    public String afisare() { //suprascriem
        return denumire + " | " + durata + "h | Sala " + sala;
    }

    @Override
    public String toString() { //suprascriem
        return afisare();
    }
    @Override
    protected void finalize() {
        System.out.println("Activitatea " + denumire + " a fost eliminata.");
    }
}
