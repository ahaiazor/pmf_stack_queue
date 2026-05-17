package zadaci;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Main {

    static void printRichest(double[][] matrix, int m, int n, int k) {
        PriorityQueue<Osoba> pq = new PriorityQueue<>(Comparator.reverseOrder());

        for (int i = 0; i < n; i++) {
            Osoba o = new Osoba();
            o.id = i + 1;
            o.suma = 0;
            for (int j = 0; j < m; j++) {
                o.suma += matrix[j][i];
            }
            pq.offer(o);
        }


        for (int i = 0; i < k; i++) {
            Osoba o = pq.poll();
            System.out.println(o);
        }

        System.out.println("======================");
    }

    public static void main(String[] args) {
        richestPeoples();
    }


    private static void richestPeoples() {
        // Matrix 1: 4x3 - Small budget allocation
        double[][] matrix1 = {
                {1250.75,  980.50,  340.20},
                {2100.00, 1750.30,  890.45},
                {3300.60, 2200.80, 1100.90},
                {4500.25, 3100.15, 2050.70}
        };
        printRichest(matrix1, 4, 3, 2);

        // Matrix 2: 6x5 - Quarterly sales figures
        double[][] matrix2 = {
                {12500.00, 9800.75,  7650.30, 4320.90, 1100.45},
                {23400.50, 18700.20, 9100.60, 5670.35, 2300.80},
                {34800.25, 27500.00, 14300.75, 8900.50, 3450.60},
                {41200.75, 33400.90, 19800.40, 11200.25, 5600.30},
                {55600.30, 44100.50, 26700.80, 15800.70, 7800.90},
                {67800.90, 58900.35, 34500.20, 21300.45, 9900.75}
        };
        printRichest(matrix2, 6, 5, 3);

        // Matrix 3: 7x2 - Weekly revenue vs expenses
        double[][] matrix3 = {
                {8500.40,  6200.75},
                {9200.60,  7100.30},
                {10500.25, 8300.90},
                {11800.75, 9500.45},
                {13200.30, 10700.60},
                {14500.90, 11900.25},
                {16000.50, 13200.80}
        };

        printRichest(matrix3, 7, 2, 2);


        /**
         === Matrix 1 ===
         Column 1: 11151.60
         Column 2: 8031.75
         Column 3: 4382.25

         === Matrix 2 ===
         Column 1: 235302.70
         Column 2: 192402.70
         Column 3: 112052.05
         Column 4: 67192.15
         Column 5: 30153.50

         === Matrix 3 ===
         Column 1: 83703.70
         Column 2: 66903.05
         */}
}
