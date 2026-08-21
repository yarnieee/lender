public class Main {
    static int[] amounts = new int[100];
    static String[] borrowers = new String[100];
    static boolean[] isPaid = new boolean[100];
    static double[] interestRates = new double[100];
    static String[] contactNumber = new String[100];
    static int loansCount = 0;

    public static void addLoan(String borrower, int amount, double interestRate, String contact) {
        borrowers[loansCount] = borrower;
        amounts[loansCount] = amount;
        interestRates[loansCount] = interestRate;
        contactNumber[loansCount] = contact;
        loansCount++;
    }

    public static void setAsPaid(String borrower) {
        for (int i = 0; i < loansCount; i++) {
            if (borrowers[i].equals(borrower)) {
                isPaid[i] = true;
            }
        }
    }

    public static void listLoans() {
        for (int i = 0; i < loansCount; i++) {
            if (!isPaid[i]) {
                System.out.println(borrowers[i] + ": " + amounts[i]);
            }
        }
    }

    public static double calculateProfitEarned() {
        double profit = 0;
        for (int i = 0; i < loansCount; i++) {
            // if the loan was repaid, add the interest to profit
            if (isPaid[i]) {
                profit = profit + (amounts[i] * interestRates[i]);
            }
        }
        return profit;
    }

    public static String printOverview() {
        String overview = "";
        for (int i = 0; i<loansCount; i++) {
            overview = overview
            + "Name: " + borrowers[i] + "\n"
            + "Amount: " + amounts[i] + "\n"
            + "Contact: " + contactNumber[i] + "\n"
            + "Interest Rate: " + interestRates[i] + "\n"
            + "Is Paid: " + isPaid[i] + "\n\n\n";
        }
        return overview;
    }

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
