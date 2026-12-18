import java.util.Locale;
import java.util.stream.IntStream;

/**
 * Standalone worked example for sample product BG-1011 (Kraft bag M). Amounts in euro cents exclude VAT.
 * Choose the lowest immediate spend that meets demand. On ties, minimize surplus.
 * A case holds five packs' worth of bags, so mixing both formats is allowed.
 * Run with a JDK 17+ using: java MarginWatch.java 400 500 600
 */
public class MarginWatch {
    static final int PACK_SIZE = 100;
    static final int CASE_SIZE = 500;
    static final int PACK_CENTS = 1999;
    static final int CASE_CENTS = 9161;

    record Quote(int packs, int cases) {
        int units() { return packs * PACK_SIZE + cases * CASE_SIZE; }
        int cost() { return packs * PACK_CENTS + cases * CASE_CENTS; }
    }

    static int ceilDivide(int n, int d) { return (n + d - 1) / d; }

    static Quote bestQuote(int demand) {
        if (demand < 1 || demand > 1000)
            throw new IllegalArgumentException("Expected 1 to 1000 bags");
        Quote best = new Quote(ceilDivide(demand, PACK_SIZE), 0);
        // For each possible case count, only buy the packs still needed.
        for (int cases = 1; cases <= ceilDivide(demand, CASE_SIZE); cases++) {
            int remaining = Math.max(0, demand - cases * CASE_SIZE);
            Quote offer = new Quote(ceilDivide(remaining, PACK_SIZE), cases);
            if (offer.cost() < best.cost()
                    || (offer.cost() == best.cost() && offer.units() < best.units())) {
                best = offer;
            }
        }
        return best;
    }

    static void printRow(int demand) {
        Quote q = bestQuote(demand);
        System.out.printf(Locale.ROOT, "%d,%d,%d,%d,%d,%d%n",
                demand, q.packs(), q.cases(), q.units(), q.units() - demand, q.cost());
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Use: java MarginWatch.java 400 500 600  or  java MarginWatch.java --all");
            System.exit(2);
        }
        System.out.println("demand,packs100,cases500,units,extra,total_cents");
        if (args.length == 1 && args[0].equals("--all")) {
            IntStream.rangeClosed(1, 1000).forEach(MarginWatch::printRow);
        } else {
            for (String value : args) printRow(Integer.parseInt(value));
        }
    }
}
