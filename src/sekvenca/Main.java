package sekvenca;

import java.util.HashMap;
import java.util.PriorityQueue;

public class Main {

    public static int izborojUkupnoPonavljanjaUgenomu(String sekvenca, String genom) {

        int indeks = genom.indexOf(sekvenca);
        int brojPonavljanja = 0;
        while(indeks != -1) {
            brojPonavljanja++;
            indeks = genom.indexOf(sekvenca, indeks + 1);
        }
        return brojPonavljanja;
    }

    public static void printSekvenca(String genom, int k, int n) {

        HashMap<String, Boolean> hm = new HashMap<>(); // nema duplikata po prirodi hash mape
        PriorityQueue<Sekvenca> pq = new PriorityQueue<>();

        for (int i = 0; i <= genom.length() - n; i++) {
            String sekvenca = genom.substring(i, n+i); // svaka sekvenca duzine n u datom genomu
            int brojPonavljanja = izborojUkupnoPonavljanjaUgenomu(sekvenca, genom);
            if (!hm.containsKey(sekvenca)) {
                Sekvenca s = new Sekvenca();
                s.tekst = sekvenca;
                s.brojPojavljivanja = brojPonavljanja;
                hm.put(sekvenca, true);
                pq.offer(s);
            }
        }

        for (int i = 0; i < k; i++) {
            Sekvenca s = pq.poll();
            System.out.println(s.tekst + " " + s.brojPojavljivanja);
        }
    }

    public static void main(String[] args) {
         String genom1 = "ACTGAGGTACCAGTCCAGTTAACCTCA";
         String genom2 = "AAAAACCCCCAAAAAGGGTTCCAAAAAGGGTTT";

         printSekvenca(genom1, 4, 3);
         printSekvenca(genom2, 3, 10);
    }
}
