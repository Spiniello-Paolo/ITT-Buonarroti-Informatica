public class Main {
    public static void main(String[] args) {
        Studente s1 = new Studente("Mario", "Rossi", "4A", "A1A1");
        Studente s2 = new Studente("Lorenzo", "Bianchi", "3C", "A1A2");
        Docente d1 = new Docente("Riccardo", "Esposito", "Informatica");
        Docente d2 = new Docente("Salvatore", "Rosa", "Lingue");

        System.out.println(s1.toString());
        System.out.println("\n" + s2.toString());
        System.out.println("\n" + d1.toString());
        System.out.println("\n" + d2.toString());
    }
}