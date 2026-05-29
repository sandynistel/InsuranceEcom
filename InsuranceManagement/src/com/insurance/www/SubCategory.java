package com.insurance.www;

public class SubCategory {
	
		private int subCategoryId;
	    private String subCategoryName;
	    private Category category;

	    public SubCategory(int subCategoryId, String subCategoryName, Category category) {
	        this.subCategoryId = subCategoryId;
	        this.subCategoryName = subCategoryName;
	        this.category = category;
	    }

	    public String getSubCategoryName() {
	        return subCategoryName;
	    }

}
