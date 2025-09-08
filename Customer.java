package crm_application;
public class Customer {
    private int customerId;
    private String company;
    private String primaryContact;
    private String contracts;

    public Customer(int customerId, String company, String primaryContact, String contracts) {
        this.customerId = customerId;
        this.company = company;
        this.primaryContact = primaryContact;
        this.contracts = contracts;
    }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getPrimaryContact() { return primaryContact; }
    public void setPrimaryContact(String primaryContact) { this.primaryContact = primaryContact; }

    public String getContracts() { return contracts; }
    public void setContracts(String contracts) { this.contracts = contracts; }

    public void addContract(String contract) { this.contracts += ", " + contract; }
    public boolean hasContracts() { return contracts != null && !contracts.isEmpty(); }

    public String toString() {
        return "Customer [customerId=" + customerId + ", company=" + company +
               ", primaryContact=" + primaryContact + ", contracts=" + contracts + "]";
    }
}