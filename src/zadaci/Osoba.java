package zadaci;

public class Osoba implements Comparable<Osoba> {
    int id;
    double suma;

    public String toString() {
        return id + ": " + suma;
    }

    @Override
    public int compareTo(Osoba o) {
        return Double.compare(this.suma, o.suma);
    }
}
