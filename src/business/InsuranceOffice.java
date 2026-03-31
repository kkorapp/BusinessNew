package business;

import java.util.ArrayList;

public class InsuranceOffice {
    private String name;
    private ArrayList<Policy> policies;

    public InsuranceOffice(String name) {
        this.name = name;
        this.policies = new ArrayList<>();
    }

    public void addPolicy(Policy policy) {
        policies.add(policy);
    }

    public void printReport() {
        System.out.println("=== " + name + " ===");

        for (Policy p : policies) {
            System.out.println(p);
            System.out.println("Risk: " + p.getRiskSummary());
            System.out.println("Renewal: " + p.calculateRenewalPremium());
            System.out.println("-------------------");
        }
    }

    public double calculateTotalPremium() {
        double sum = 0;

        for (Policy p : policies) {
            sum += p.calculateFinalPremium();
        }

        return Math.round(sum * 100.0) / 100.0;
    }

    public double calculateTotalRenewalForecast() {
        double sum = 0;

        for (Policy p : policies) {
            sum += p.calculateRenewalPremium();
        }

        return Math.round(sum * 100.0) / 100.0;
    }

    public int countHighRiskPolicies() {
        int count = 0;

        for (Policy p : policies) {
            if (p.getRiskLevel() >= 4) {
                count++;
            }
        }

        return count;
    }

    public Policy findByNumber(String number) {
        for (Policy p : policies) {
            if (p.getPolicyNumber().equals(number)) {
                return p;
            }
        }
        return null;
    }
}