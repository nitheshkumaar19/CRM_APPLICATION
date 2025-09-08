package crm_application;
public class CRMAppMain {
    public static void main(String[] args) {
        CRMManager crm = new CRMManager();

        User u1 = new User(101, "nithesh","support","nithesh@crm.com");
        SalesManager sm1 = new SalesManager(201, "gopi", "Sales Manager", "gopa@crm.com", true);
        crm.addUser(u1);
        crm.addUser(sm1);

        System.out.println(" Users Added:-");
        System.out.println(u1);
        System.out.println(sm1);

        Lead l1 = new Lead(301, "Tata Ltd", "linesh", "New", 75);
        Lead l2 = new Lead(302, "infosys", "pradeep","Contacted", 60);
        Lead l3 = new Lead(303, "TechSoft", "Anish", "Qualified", 90);
        crm.addLead(l1);
        crm.addLead(l2);
        crm.addLead(l3);

        System.out.println("\n Leads Added:-");
        System.out.println(l1);
        System.out.println(l2);
        System.out.println(l3);

        System.out.println("\n Convert Lead 301 to Customer:-");
        crm.convertLead(301, 501);

        System.out.println("\n Search Leads by Company 'infosys':-");
        for (Lead lead : crm.searchByCompany("infosys")) {
            System.out.println(lead);
        }

        System.out.println("\n Leads with Satus 'Qualified':-");
        for (Lead lead : crm.listByStatus("Qualified")) {
            System.out.println(lead);
        }

        System.out.println("\n Leads Per Owner Report:-");
        crm.leadsPerOwner();

        System.out.println("\n Conversions This Week Report:-");
        crm.conversionsThisWeek();
    }
}