import business.InsuranceOffice;
import business.Policy;

public class Main {
    public static void main(String[] args) {

        InsuranceOffice office = new InsuranceOffice("Secure Future");

        Policy p1 = new Policy("CAR-101", "Anna", 900, 3, 72000, true, true);
        Policy p2 = new Policy("CAR-102", "Piotr", 840, 4, 54000, false, false);
        Policy p3 = new Policy("CAR-103", "Karolina", 780, 2, 46000, true, false);

        office.addPolicy(p1);
        office.addPolicy(p2);
        office.addPolicy(p3);

        office.printReport();

        System.out.println("Total premium: " + office.calculateTotalPremium());
        System.out.println("Total renewal: " + office.calculateTotalRenewalForecast());
        System.out.println("High risk count: " + office.countHighRiskPolicies());

        System.out.println("Created policies: " + Policy.getCreatedPolicyCount());

        System.out.println(p1.getRiskSummary());
        System.out.println("Renewal p1: " + p1.calculateRenewalPremium());

        System.out.println(p1.equals(new Policy("CAR-101", "X", 100, 1, 10000, false, false)));

        Policy found = office.findByNumber("CAR-102");
        System.out.println("Found: " + found);
    }
}