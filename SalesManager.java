package crm_application;
public class SalesManager extends User {
    private boolean canApproveDiscounts;

    public SalesManager(int id, String name, String role, String email, boolean canApproveDiscounts) {
        super(id, name, role, email);
        this.canApproveDiscounts = canApproveDiscounts;
    }

    public boolean canApprove() { return canApproveDiscounts; }
    public void setCanApprove(boolean canApproveDiscounts) { this.canApproveDiscounts = canApproveDiscounts; }

    public void approveContract(int customerId, String note) {
        System.out.println("Contract for Customer " + customerId + " approved with note: " + note);
    }

    public String toString() {
        return super.toString() + " | SalesManager [canApproveDiscounts=" + canApproveDiscounts + "]";
    }
}


