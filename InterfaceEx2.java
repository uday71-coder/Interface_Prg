package interfacepack;

//multiple inheritance using interfaces.
interface Account {
	void createAccount(String cname, long accno, double balance);

	void printAccount();
}

interface Transaction {
	void deposit(double amount);

	void withdraw(double amount);
}

class Bank implements Account, Transaction {
	private String cname;
	private long accno;
	private double balance;

	@Override
	public void deposit(double amount) {
		balance += amount;
		System.out.println("Amount Deposited : " + amount);

	}

	@Override
	public void withdraw(double amount) {
		balance -= amount;
		System.out.println("Amount withdrawn : " + amount);

	}

	@Override
	public void createAccount(String cname, long accno, double balance) {
		this.cname = cname;
		this.accno = accno;
		this.balance = balance;
		System.out.println("Account Created.");

	}

	@Override
	public void printAccount() {
		System.out.println("Account Details.");
		System.out.println("-".repeat(50));
		System.out.println("Customer Name = " + cname);
		System.out.println("Account Number = " + accno);
		System.out.println("Balance = " + balance);
		System.out.println("-".repeat(50));

	}

}

public class InterfaceEx2 {

	public static void main(String[] args) {
		Bank b = new Bank();
		b.createAccount("Uday Sai", 411536978L, 250000.00);
		b.deposit(65000.00);
		b.withdraw(15000.00);
		System.out.println();
		System.out.println("-".repeat(50));
		b.printAccount();

	}

}
