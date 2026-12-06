public class PermanentStaff extends HotelStaff {

    private double monthlySalary;

    public PermanentStaff(String staffId, String staffName,
                          String department, double monthlySalary) {

        super(staffId, staffName, department);

        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateMonthlyPay() {
        return monthlySalary;
    }
}