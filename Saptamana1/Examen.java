public class Examen extends Activitate {
    private String data;
    private String tipExamen;

    public Examen(String denumire, int durata, String sala, String data, String tipExamen) {
        super(denumire, durata, sala);
        this.data = data;
        this.tipExamen = tipExamen;
    }

    public String getData() {
        return data; 
    }
    public String getTipExamen() {
        return tipExamen; 
    }
    @Override
    public String afisare() {
        return "EXAMEN: " + super.afisare() + " | Data: " + data + " | Tip: " + tipExamen;
    }
    @Override
    protected void finalize() {
        System.out.println("Examenul " + getDenumire() + " a fost eliminat.");
    }
}
