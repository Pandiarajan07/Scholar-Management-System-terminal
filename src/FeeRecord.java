public class FeeRecord {
    private String scholarId;
    private double totalFee;
    private double paidAmount;

    public FeeRecord(String scholarId, double totalFee, double paidAmount) {
        this.scholarId = scholarId;
        this.totalFee = totalFee;
        this.paidAmount = paidAmount;
    }

    public double getBalance() {
        return totalFee - paidAmount;
    }

    public String getScholarId() { return scholarId; }
    public double getTotalFee() { return totalFee; }
    public double getPaidAmount() { return paidAmount; }

    public String toFileString() {
        return scholarId + "," + totalFee + "," + paidAmount;
    }

    public static FeeRecord fromFileString(String data) {
        String[] p = data.split(",");
        if (p.length == 3) {
            return new FeeRecord(p[0], Double.parseDouble(p[1]), Double.parseDouble(p[2]));
        }
        return null;
    }
}
