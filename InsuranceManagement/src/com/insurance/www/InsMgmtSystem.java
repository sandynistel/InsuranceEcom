package com.insurance.www;

public class InsMgmtSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Admin admin = new Admin(
                1,
                "Admin",
                "admin@gmail.com",
                "admin123");

        Customer customer = new Customer(
                101,
                "John",
                "john@gmail.com",
                "john123");

        Category category =
                new Category(1, "Life Insurance");

        SubCategory subCategory =
                new SubCategory(1,
                        "Term Insurance",
                        category);

        Policy policy =
                new Policy(1001,
                        "Life Shield",
                        5000,
                        20);

        admin.login();
        admin.addCategory(category);
        admin.addPolicy(policy);

        customer.login();
        customer.applyPolicy(policy);
        customer.viewPolicies();
        
        
		
	}

}


