public class Main {
    public static void main(String[] args) {
        addLoan("Alice Betsy", 100, 0.1, "89264297");
        addLoan("Ben Chee", 50, 0.2, "972839387");
        addLoan("Chris Davis", 30, 0.3, "729332479");
        addLoan("Bob", 100, 1.0, "93864823");
        setAsPaid("Ben Chee");
        setAsPaid("Bob");
        listLoans();
        System.out.println("profit: " + calculateProfitEarned());

        System.out.println(printOverview());
    }
}
