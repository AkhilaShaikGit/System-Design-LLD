package SingleResponsibilityPrinciple;

public class Client {
	
	public static void main(String[] args) {
		DepositAccount fd = new FixedDeposit(1000000);
		System.out.println("Depositing Amount in Fixed Account");
		System.out.println(fd.deposite(40000));
		System.out.println(fd.interest(2));
		WithdrawableAccount wda = new CurrentAccount(4000);
		System.out.println("Depositing Amount in Withdrawable Account");
		System.out.println(wda.deposit(20000));
		System.out.println(wda.withdraw(400));
	}
	
	
}
