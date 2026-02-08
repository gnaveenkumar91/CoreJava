package com.projects;
//child or sub or derived 
public class HomeLoan extends LoanImpl { 
   void 	getDocumentInfo() {
	   System.out.println("all the documents successfully!");
   }
   void homeLoanBasicInfo() {
	   System.out.println("house loan can help to reduce ur tax under 80c section");
   }
  @Override
   public Number  getROI() {
	   return 8.0;
   }

	public static void main(String[] args) throws Exception {
		System.out.println("main method started");
		//obj creations-->4 ways
		//HomeLoan h2=new HomeLoan(); 
		 //LoanImpl l1=new LoanImpl(); 
		 //LoanImpl l2=new HomeLoan();
		 //HomeLoan h3=new LoanImpl();//Type mismatch: cannot convert from LoanImpl to HomeLoan
		 //HomeLoan h3=(HomeLoan) new LoanImpl();//" java.lang.ClassCastException:
		
		System.out.println("welcome to Home loan");
		HomeLoan hl=new HomeLoan();
		hl.getDocumentInfo();
		hl.homeLoanBasicInfo();
		double salary = hl.getCustomerSal();
		int cibil = hl.getCibilScore();
		boolean isValidCust = hl.isAdharAndPanDetails();

		if (salary >= 600000.00 && cibil >= 700 && isValidCust) {
			System.out.println("congratulations your loan approved !!");
			System.out.println("the current ROI Of PL is : " + hl.getROI());
			System.out.println("can you enter your address details : ");
			String address = hl.getAddressDetails();

			System.out.println("your enter address details are : " + "\n" + address);
		} else {
			System.out.println("sorry for the inconvience caused,your loan got rejected");
			System.out.println("try your luck next time !! thanks for your time");
		}

	}

}
