package com.insurance.www;

import java.util.ArrayList;
import java.util.List;

public class Customer extends User {
	
	 	private List<Policy> purchasedPolicies = new ArrayList<>();

	    public Customer(int userId, String name, String email, String password) {
	        super(userId, name, email, password);
	    }

	    public void applyPolicy(Policy policy) {
	        purchasedPolicies.add(policy);
	        System.out.println("Applied for Policy: " + policy.getPolicyName());
	    }

	    public void viewPolicies() {
	        System.out.println("Policies Owned:");
	        for (Policy p : purchasedPolicies) {
	            System.out.println(p.getPolicyName());
	        }
	    }

	    public String getName() {
	        return name;
	    }
}
