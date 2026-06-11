
// IN A  banking application different account types
// (savings, current, fixed deposit) override the calculateInterest() 
//method based on their specific interest rates.

class Banking{

  public static void main(String[] args) {

	Banking savings = new Savings();
	Banking current = new Current();
	Banking fixedDeposit = new FixedDeposit();

	float savingsInterest = calculateInterest(10000, 2, 13.4f);
	float currentInterest = calculateInterest(20000, 3, 14.2f);
	float fixedDepositInterest = calculateInterest(30000, 4, 10.4f);

	System.out.println("Savings interest: " + savingsInterest +
			"Current interest: " + currentInterest  +
			"fixed deposit interest: " + fixedDepositInterest );
  }

   public float calculateInterest(float principal, int time, float interestRate) {
	float interest = (principal * time * interestRate) / 100;
	return interest;
   }

}

  class Savings extends Banking{

	@Override
	public float calculateInterest( float principal, int time, float interestRate) {
	float interest = (principal * time * 13.4f) / 100;
	return interest;
   }

  }

  class Current extends Banking{

	@Override
	public float calculateInterest( float principal, int time, float interestRate) {
	float interest = (principal * time * 14.2f) / 100;
	return interest;
   }


  }

  class FixedDeposit extends Banking{

	@Override
	public float calculateInterest( float principal, int time, float interestRate) {
	float interest = (principal * time * 10.4f) / 100;
	return interest;
   }
  }

public class BankingInterest{
  public static void main(String[] args) {

	Banking savings = new Savings();
	Banking current = new Current();
	Banking fixedDeposit = new FixedDeposit();

	float savingsInterest = calculateInterest(10000, 2, 13.4f);
	float currentInterest = calculateInterest(20000, 3, 14.2f);
	float fixedDepositInterest = calculateInterest(30000, 4, 10.4f);

	System.out.println("Savings interest: " + savingsInterest +
			"Current interest: " + currentInterest  +
			"fixed deposit interest: " + fixedDepositInterest );
  }
}