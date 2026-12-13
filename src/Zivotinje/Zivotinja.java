package Zivotinje;

public abstract class Zivotinja {
    private String ime;
    private int godine;

    public Zivotinja(String ime, int godine) {
        setIme(ime);
        setGodine(godine);
    }

    public String getIme() { return ime; }
    public void setIme(String ime) {
        if (ime == null || ime.isEmpty())
            throw new IllegalArgumentException("Ime ne sme biti prazno");
        this.ime = ime;
    }

    public int getGodine() { return godine; }
    public void setGodine(int godine) {
        if (godine < 0)
            throw new IllegalArgumentException("Godine ne mogu biti negativne");
        this.godine = godine;
    }

    public abstract String glas();

    @Override
    public String toString() {
        return ime + " (" + godine + " god.) - " + glas();
    }
}