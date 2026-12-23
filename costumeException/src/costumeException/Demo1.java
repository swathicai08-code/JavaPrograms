package costumeException;

class InsufficientBalanceException extends Exception{
	InsufficientBalanceException(String Message){
		super(Message);
	}
}
public class Demo1 {
	static void withdraw(int balance,int amount) throws InsufficientBalanceException{
		if(amount>balance) {
			throw new InsufficientBalanceException(
					"insufficient balance");
			
		}
		System.out.println("Withdraw complete");
	}
	public static void main(String[] args) {
		int balance=1000;
		try {
			withdraw(balance,5000);
		}
		catch(InsufficientBalanceException e) {
			System.out.println(e.getMessage());
		}
	}

}