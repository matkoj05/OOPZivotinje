package Zivotinje;
import java.util.ArrayList;
import java.util.List;

public class Vrt {
    private List<Zivotinja> zivotinje;

    public Vrt() {
        zivotinje = new ArrayList<>();
    }

    public void dodaj(Zivotinja z) {
        zivotinje.add(z);
    }

    public void ispisiSve() {
        for (Zivotinja z : zivotinje) {     // polimorfizam
            System.out.println(z);
        }
    }

    public void hraniSve() {
        for (Zivotinja z : zivotinje) {
            if (z instanceof KucniLjubimac) {
                ((KucniLjubimac) z).hrani();   // polimorfizam preko interfejsa
            }
        }
    }
}
