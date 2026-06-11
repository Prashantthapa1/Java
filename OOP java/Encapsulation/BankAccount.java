import java.util.Scanner;

class AccountInfo {
    Scanner sc = new Scanner(System.in);
    private int PIN, accountNo;
    private double balance;

    public void setPIN(int PIN) {
        this.PIN = PIN;
    }

    public void setAccountNo(int accountNo) {
        this.accountNo = accountNo;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public int getPIN() {
        return PIN;
    }

    public int getAccountNo() {
        return accountNo;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit() {
        System.out.print("Amount you want to deposit: ");
        int amount = sc.nextInt();
        sc.nextLine();

        if (amount > 0) {
            balance += amount;
            setBalance(amount);
            System.out.println("Successfully deposited amount: " + amount + " final amount: " + getBalance());
        } else {
            System.out.println("error");
        }
    }

    public void withdraw() {
        System.out.print("Amount you want to withdraw: ");
        double amount = sc.nextInt();
        sc.nextLine();
        if (balance > 0 && amount < balance) {
            balance -= amount;
            System.out.println("Rs. " + amount + "has been withdrawn from your account.");
        } else {
            System.out.println("error occured!");
        }
    }

    public void displayAmount(){
        System.out.println("Amount " + getBalance());
    }

    public void change() {

    }
}

    public class BankAccount{

        public static void main(String[] args){
            AccountInfo acc = new AccountInfo();
            Scanner scc = new Scanner(System.in);

            while(true){
                System.out.println("Welcome to Banking System!");
                System.out.println("To withdraw amount press 2:");
                System.out.println("To deposit amount press 1:");
                System.out.println("To change PIN press 3:");
                System.out.println("To exit the system, press 4");
                System.out.print("Select any number: ");
                int choice = scc.nextInt();
                scc.nextLine();

                switch(choice){
                    case 1:
                        acc.deposit();
                        break;
                    case 2:
                        acc.withdraw();
                        break;
                    case 3:
                        acc.change();
                        break;
                    case 4:
                        System.out.println("Exiting...");
                        return;
                    case 5:
                        acc.displayAmount();
                        break;
                    default:
                        System.out.println("choose correct number.");
                }
            }

        }
    }
