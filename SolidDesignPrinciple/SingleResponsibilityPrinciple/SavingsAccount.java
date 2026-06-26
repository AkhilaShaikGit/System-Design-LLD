package SingleResponsibilityPrinciple;

public class SavingsAccount implements WithdrawableAccount {

	double totalAmount ;
	
	public SavingsAccount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	@Override
	public String deposit(double cash) {
		totalAmount += cash;
		return "Total Bank Balance After deposit :" + totalAmount;
	}

	@Override
	public String withdraw(double cash) {
		totalAmount -= cash;
		return "Total Bank Balance After withdrawal of money :"+totalAmount;
	}

}
