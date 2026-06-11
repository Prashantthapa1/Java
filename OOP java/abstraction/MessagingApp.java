/* Create an interface MessagingService with a method sendMessage(String message). 
Implement this interface for different messaging platforms like EmailService, SMSService, and WhatsAppService. 
Each implementation should simulate sending a message.  */


interface MessagingService{
 void sendMessage(String msg);
}

 class EmailService implements MessagingService{
  public void sendMessage(String msg){
	System.out.println("email Message: " +msg);
   }
}

class SMSService implements MessagingService{
 public void sendMessage(String msg){
	System.out.println("SMS Message: " +msg);
   }
}

class WhatsAppService implements MessagingService{
  public void sendMessage(String msg){
	System.out.println("WhatsApp Message: " +msg);
   }
}

public class MessagingApp{
 public static void main(String[] args) {
    EmailService ems = new EmailService();
    WhatsAppService whs = new WhatsAppService();
    SMSService smss = new SMSService();
	
	ems.sendMessage("Hello email users: ");
	whs.sendMessage("hello whats app user.");
	smss.sendMessage("bla bla ");

 }
}




