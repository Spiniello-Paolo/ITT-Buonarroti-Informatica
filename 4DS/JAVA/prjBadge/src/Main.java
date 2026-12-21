public class Main {
    public static void main(String[] args) {

        Badge<String> badgeStringa = new Badge<>();
        badgeStringa.setCodice("EMP-123A");
        String codiceStringa = badgeStringa.getCodice();
        System.out.println("Badge con codice String: " + codiceStringa);

        Badge<Integer> badgeNumero = new Badge<>();
        badgeNumero.setCodice(10045);
        Integer codiceNumero = badgeNumero.getCodice();
        System.out.println("Badge con codice Integer: " + codiceNumero);

        System.out.println(badgeStringa);
        System.out.println(badgeNumero);
    }
}