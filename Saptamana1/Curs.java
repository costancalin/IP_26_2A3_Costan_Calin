public class Curs extends Activitate {
    private String profesor;
    private int nrStudenti;
    private boolean obligatoriu;

    public Curs(String denumire, int durata, String sala, String profesor, int nrStudenti, boolean obligatoriu) {
        super(denumire, durata, sala);
        this.profesor = profesor;
        this.nrStudenti = nrStudenti;
        this.obligatoriu = obligatoriu;
    }

    public String getProfesor() { 
        return profesor; 
    }
    public int getNrStudenti() { 
        return nrStudenti; 
    }
    public boolean isObligatoriu() { 
        return obligatoriu; 
    }
    @Override
    public String afisare() { //suprascrierea
        String tip;
        if (obligatoriu) {
            tip = "Obligatoriu";
        } else {
            tip = "Optional";
        }
        return "CURS: " + super.afisare() + " | " + profesor + " | " + nrStudenti + " studenti" + " | " + tip;
    }

    @Override
    protected void finalize() {
        System.out.println("Cursul " + getDenumire() + " a fost eliminat.");
    }
}
