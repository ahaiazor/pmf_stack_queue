package sekvenca;

public class Sekvenca implements Comparable<Sekvenca>{

    int brojPojavljivanja;
    String tekst;

    @Override
    public int compareTo(Sekvenca o) {
        return o.brojPojavljivanja - this.brojPojavljivanja;
    }
}
