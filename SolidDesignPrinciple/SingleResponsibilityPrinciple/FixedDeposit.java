package SingleResponsibilityPrinciple;

public class FixedDeposit implements DepositAccount{
	
	double totalAmount;
	
	public FixedDeposit(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	@Override
	public String deposite(double cash) {
		totalAmount += cash;
	return "Total fixed deposit amount : "+totalAmount;
	}

	@Override
	public String interest(int years) {
		
		if(years >0 && years <=3) {
			return "You will get 7% interest means : "+ this.totalAmount *(0.07);
		}else if(years>4 && years <=7) {
			return "You will get 9% interest means : "+ this.totalAmount *(0.09);
		}else {
			return "You will get 10% interest means : "+ this.totalAmount *(0.10);
		}
		
	}

}
