class Bank {
	int deposit;
	void setDeposit(int deposit) {
		this.deposit = deposit;
	}
	
	void showDeposit() {
		System.out.println("私の全財産は" + deposit + "円です");
	}
	
}
public class Exp17_1 {
	public static void main(String[] args) {
		Bank myBank = new Bank();
		int deposit = 100000;
		myBank.setDeposit(deposit);
		myBank.showDeposit();
	}
}