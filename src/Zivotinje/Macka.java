package Zivotinje;

public class Macka extends Zivotinja implements KucniLjubimac {
    public Macka(String ime, int godine) {
        super(ime, godine);
    }

    @Override
    public String glas() { return "Mijau!"; }

    @Override
    public void hrani() { System.out.println(getIme() + " je nahranjena."); }

    @Override
    public void mazi()  { System.out.println(getIme() + " je pomazena."); }
}
