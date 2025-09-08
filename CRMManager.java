package crm_application;

import java.util.*;

public class CRMManager {
    private List<User> users = new ArrayList<>();
    private List<Lead> leads = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();

    public void addUser(User u) {
        users.add(u);
    }
    public User getUserById(int id) {
        for (User u : users) {
            if (u.getId() == id) return u;
        }
        return null;
    }

    public void addLead(Lead l) {
        leads.add(l);
    }
    public Lead getLeadById(int id) {
        for (Lead l : leads) {
            if (l.getLeadId() == id) return l;
        }
        return null;
    }
    public List<Lead> listByStatus(String status) {
        List<Lead> result = new ArrayList<>();
        for (Lead l : leads) {
            if (l.getStatus().equalsIgnoreCase(status)) {
                result.add(l);
            }
        }
        return result;
    }

    public List<Lead> search(String name) {
        List<Lead> result = new ArrayList<>();
        for (Lead l : leads) {
            if (l.getContactPerson().equalsIgnoreCase(name)) {
                result.add(l);
            }
        }
        return result;
    }
    public List<Lead> searchByCompany(String company) {
        List<Lead> result = new ArrayList<>();
        for (Lead l : leads) {
            if (l.getCompany().equalsIgnoreCase(company)) {
                result.add(l);
            }
        }
        return result;
    }
    public List<Lead> searchByPhone(String phone) {
        return new ArrayList<>();
    }

    public boolean convertLead(int leadId, int customerId) {
        Lead l = getLeadById(leadId);
        if (l != null) {
            Customer c = new Customer(customerId, l.getCompany(), l.getContactPerson(), "Initial Contract");
            customers.add(c);
            leads.remove(l);
            System.out.println("Lead " + leadId + " converted to Customer " + customerId);
            return true;
        }
        return false;
    }

    public void leadsPerOwner() {
     
        for (Lead l : leads) {
            System.out.println(l);
        }
    }
    public void conversionsThisWeek() {
       
        for (Customer c : customers) {
            System.out.println(c);
        }
    }
}