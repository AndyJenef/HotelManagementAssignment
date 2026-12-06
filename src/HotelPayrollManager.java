import java.util.ArrayList;

public class HotelPayrollManager {

    private ArrayList<HotelStaff> staffList;

    public HotelPayrollManager() {
        staffList = new ArrayList<>();
    }

    // Add an employee to the collection
    public void addStaff(HotelStaff staff) {
        staffList.add(staff);
    }

    // Display details of all employees
    public void displayAllStaff() {

        System.out.println("\n===== HOTEL STAFF DETAILS =====");

        for (HotelStaff staff : staffList) {
            staff.displayStaffDetails();
            System.out.println("-------------------------");
        }
    }

    // Calculate total monthly payroll
    public double calculateTotalPayroll() {

        double total = 0;

        for (HotelStaff staff : staffList) {
            total += staff.calculateMonthlyPay();
        }

        return total;
    }

    // Identify the employee with the highest monthly pay
    public void displayHighestPaidEmployee() {

        if (staffList.isEmpty()) {
            System.out.println("No employees have been added.");
            return;
        }

        HotelStaff highestPaid = staffList.get(0);

        for (HotelStaff staff : staffList) {

            if (staff.calculateMonthlyPay()
                    > highestPaid.calculateMonthlyPay()) {

                highestPaid = staff;
            }
        }

        System.out.println("\n===== HIGHEST PAID EMPLOYEE =====");

        System.out.println("Name: " + highestPaid.getStaffName());

        System.out.println("Monthly Pay: GH₵"
            + highestPaid.calculateMonthlyPay());
    }

    // Test the payroll system
    public static void main(String[] args) {

        HotelPayrollManager manager = new HotelPayrollManager();

        // Two permanent employees
        manager.addStaff(new PermanentStaff(
            "P001", "John Mensah", "Reception", 3000
        ));

        manager.addStaff(new PermanentStaff(
            "P002", "Sarah Adams", "Management", 4000
        ));

        // Two contract employees
        manager.addStaff(new ContractStaff(
            "C001", "Peter Brown", "Cleaning", 100, 20
        ));

        manager.addStaff(new ContractStaff(
            "C002", "Mary Annan", "Security", 120, 22
        ));

        // Two commission employees
        manager.addStaff(new CommissionStaff(
            "M001", "David Owusu", "Sales", 1500, 10000, 0.05
        ));

        manager.addStaff(new CommissionStaff(
            "M002", "Grace Boateng", "Marketing", 1800, 15000, 0.10
        ));

        // Display all employees
        manager.displayAllStaff();

        // Display total payroll
        System.out.println("\n===== TOTAL MONTHLY PAYROLL =====");

        System.out.println("Total Payroll: GH₵"
            + manager.calculateTotalPayroll());

        // Display highest-paid employee
        manager.displayHighestPaidEmployee();
    }
}