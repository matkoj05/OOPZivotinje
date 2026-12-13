package Zivotinje;
public class Main {
    public static void main(String[] args) {
        Vrt vrt = new Vrt();
        vrt.dodaj(new Pas("Reks", 3, "Lovački"));
        vrt.dodaj(new Pas("Bela", 5, "Šarplaninac"));
        vrt.dodaj(new Macka("Mici", 2));
        vrt.dodaj(new Papagaj("Kiki", 1, "Zelena"));

        System.out.println("Životinje u vrtu");
        vrt.ispisiSve();

        System.out.println(" Hranjenje");
        vrt.hraniSve();
        try {
            Pas p = new Pas("Test", 1, "Nepoznata");
            p.setGodine(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("\nGreška: " + e.getMessage());
        }
    }
}
