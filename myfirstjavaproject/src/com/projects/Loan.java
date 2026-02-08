package com.projects;

public interface Loan {
	boolean isAdharAndPanDetails();
	Number getROI() throws Exception;
	int getCibilScore();
	double getCustomerSal();
	String getAddressDetails();

}
