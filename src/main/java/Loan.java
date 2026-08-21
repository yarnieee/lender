public class Loan {
    private int amount;
    private String borrower;
    private boolean isPaid;
    private double interestRate;
    private String contactNumber;

    public Loan(int inputAmount, String inputBorrower, boolean inputIsPaid, double inputInterestRate, String inputContactNumber) {
        this.amount = inputAmount;
        this.borrower = inputBorrower;
        this.isPaid = inputIsPaid;
        interestRate = inputInterestRate;
        contactNumber = inputContactNumber;
    }

    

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


    // ctrl . -> generate getter and setter methods
    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getBorrower() {
        return borrower;
    }

    public void setBorrower(String borrower) {
        this.borrower = borrower;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean isPaid) {
        this.isPaid = isPaid;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }
}
