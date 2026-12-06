public class CommissionStaff extends HotelStaff {

    private double basicSalary;
    private double totalSales;
    private double commissionRate;

    public CommissionStaff(String staffId, String staffName,
                           String department, double basicSalary,
                           double totalSales, double commissionRate) {

        super(staffId, staffName, department);

        this.basicSalary = basicSalary;
        this.totalSales = totalSales;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculateMonthlyPay() {
        return basicSalary + (totalSales * commissionRate);
    }
}