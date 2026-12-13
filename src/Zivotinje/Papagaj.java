package Zivotinje;

public class Papagaj extends Zivotinja implements KucniLjubimac {
    private String boja;

    public Papagaj(String ime, int godine, String boja) {
        super(ime, godine);
        if (boja == null || boja.isEmpty())
            throw new IllegalArgumentException("Boja ne sme biti prazna");
        this.boja = boja;
    }

    public String getBoja() { return boja; }

    @Override
    public String glas() { return "Ću ću!"; }

    @Override
    public void hrani() { System.out.println(getIme() + " je nahranjen."); }

    @Override
    public void mazi()  { System.out.println(getIme() + " je pomazen."); }
}
