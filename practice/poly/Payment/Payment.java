
class PaymentBase{

  public void processPayment(){
	System.out.println("processing payment of base class. ");
  }
}

class CreditCardPayment extends PaymentBase{

  @Override
  public void processPayment(){
	System.out.println("processing credit card payment. ");
  }
}

class UPIPayment extends PaymentBase{
 
 @Override
  public void processPayment(){
	System.out.println("processing upi payment. ");
  }
}

public class Payment extends PaymentBase{
  public static void main(String []args) {

	PaymentBase crcardpay = new CreditCardPayment();
	PaymentBase upipay = new UPIPayment();

	crcardpay.processPayment();
	upipay.processPayment();

   }
}


















