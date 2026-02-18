public class Main {
    public static void main(String[] args) {
        Curs poo = new Curs("Programare Orientata pe Obiecte", 2, "401", "Prof. Costan", 120, true);
        Curs sd = new Curs("Structuri de Date", 2, "402", "Prof. Alexie", 95, true);
        Curs optional = new Curs("Inteligenta Artificiala", 1, "903", "Prof. Gavrilean", 40, false);

        Examen examPOO = new Examen("Examen POO", 3, "902", "2026-06-15", "scris");
        Examen examSD = new Examen("Examen SD", 2, "301", "2026-06-18", "practic");

        System.out.println("Activitati");
        Activitate[] activitati = {poo, sd, optional, examPOO, examSD};
        for (Activitate a : activitati) {
            System.out.println(a);
        }

        Activitate gol = new Activitate();
        System.out.println(gol);

        gol.setDenumire("Activitate noua");
        gol.setSala("302");
        System.out.println(gol);
    }
}
