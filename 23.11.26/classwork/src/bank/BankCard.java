package bank;

public class BankCard {
	String owner;
	int balance;

	public BankCard(String owner) {
		this.owner = owner;
		balance = 0;
	}

	public boolean deposit(int amount) {
		if (amount <= 0) {
			return false;
		}

		balance += amount;
		return true;
	}

	public boolean withdraw(int amount) {
		if (amount <= 0 || amount > balance) {
			return false;
		}

		balance -= amount;
		return true;
	}

	public void getBalance() {
		System.out.println("Balance: " + balance);
	}

	public void getOwner() {
		System.out.println("Owner is " + owner);
	}
}