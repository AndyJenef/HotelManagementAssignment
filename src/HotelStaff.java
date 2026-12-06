public abstract class HotelStaff {

    protected String staffId;
    protected String staffName;
    protected String department;

    public HotelStaff(String staffId, String staffName,
                      String department) {

        this.staffId = staffId;
        this.staffName = staffName;
        this.department = department;
    }

    public String getStaffName() {
        return staffName;
    }

    public abstract double calculateMonthlyPay();

    public void displayStaffDetails() {

        System.out.println("Staff ID: " + staffId);
        System.out.println("Staff Name: " + staffName);
        System.out.println("Department: " + department);
        System.out.println("Monthly Pay: GH₵"
            + calculateMonthlyPay());
    }
}