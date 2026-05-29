package com.insurance.www;

public class Admin extends User {
	
	public Admin(int userId, String name, String email, String password) {
        super(userId, name, email, password);
    }

    public void addCategory(Category category) {
        System.out.println("Category Added: " + category.getCategoryName());
    }

    public void addPolicy(Policy policy) {
        System.out.println("Policy Added: " + policy.getPolicyName());
    }

    public void viewUsers() {
        System.out.println("Displaying User List...");
    }

    public void activatePolicy(Customer customer, Policy policy) {
        System.out.println("Policy Activated for " + customer.getName());
    }

    public void cancelPolicy(Customer customer, Policy policy) {
        System.out.println("Policy Cancelled for " + customer.getName());
    }

}
