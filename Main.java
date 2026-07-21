import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Text: ");
        String text = sc.nextLine();

        System.out.print("Enter Pattern: ");
        String pattern = sc.nextLine();

        System.out.println("\n========== STRING MATCHING COMPARISON ==========\n");

        long start, end;

        start = System.nanoTime();
        int naiveMatches = NaiveSearch.search(text, pattern);
        end = System.nanoTime();

        long naiveTime = end - start;

        start = System.nanoTime();
        int rkMatches = RabinKarp.search(text, pattern);
        end = System.nanoTime();

        long rkTime = end - start;

        start = System.nanoTime();
        int kmpMatches = KMP.search(text, pattern);
        end = System.nanoTime();

        long kmpTime = end - start;

        System.out.println("---------------------------------------------");
        System.out.printf("%-15s %-10s %-15s\n",
                "Algorithm", "Matches", "Time(ns)");
        System.out.println("---------------------------------------------");

        System.out.printf("%-15s %-10d %-15d\n",
                "Naive", naiveMatches, naiveTime);

        System.out.printf("%-15s %-10d %-15d\n",
                "Rabin-Karp", rkMatches, rkTime);

        System.out.printf("%-15s %-10d %-15d\n",
                "KMP", kmpMatches, kmpTime);

        System.out.println("---------------------------------------------");
    }
}