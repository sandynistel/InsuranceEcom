package com.insurance.www;

public class Policy {
	
	private int policyId;
    private String policyName;
    private double premiumAmount;
    private int policyTerm;

    public Policy(int policyId, String policyName,
                  double premiumAmount, int policyTerm) {

        this.policyId = policyId;
        this.policyName = policyName;
        this.premiumAmount = premiumAmount;
        this.policyTerm = policyTerm;
    }

    public String getPolicyName() {
        return policyName;
    }

    public double getPremiumAmount() {
        return premiumAmount;
    }

}
