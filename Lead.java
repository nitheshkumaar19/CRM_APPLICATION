package crm_application;
public class Lead {
    private int leadId;
    private String company;
    private String contactPerson;
    private String status;
    private int score;

    public Lead(int leadId, String company, String contactPerson, String status, int score) {
        this.leadId = leadId;
        this.company = company;
        this.contactPerson = contactPerson;
        this.status = status;
        this.score = score;
    }
    public int getLeadId() { return leadId; }
    public void setLeadId(int leadId) { this.leadId = leadId; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getContactPerson() { return contactPerson; }
    public void setContactPerson(String contactPerson) { this.contactPerson = contactPerson; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public void markContacted() { this.status = "Contacted"; }
    public void markQualified() { this.status = "Qualified"; }
    public void markLost() { this.status = "Lost"; }

    public String toString() {
        return "Lead [leadId=" + leadId + ", company=" + company + ", contactPerson=" + contactPerson +
               ", status=" + status + ", score=" + score + "]";
    }
}