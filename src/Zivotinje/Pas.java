package Zivotinje;

public class Pas extends Zivotinja implements KucniLjubimac {
    private String rasa;

    public Pas(String ime, int godine, String rasa) {
        super(ime, godine);
        if (rasa == null || rasa.isEmpty())
            throw new IllegalArgumentException("Rasa ne sme biti prazna");
        this.rasa = rasa;
    }

    public String getRasa() { return rasa; }

    @Override
    public String glas() { return "Av av!"; }

    @Override
    public void hrani() { System.out.println(getIme() + " je nahranjen."); }

    @Override
    public void mazi()  { System.out.println(getIme() + " je pomazen."); }
}