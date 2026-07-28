import java.util.Scanner;
public class AtmMenu {
    private double balance = 1000.0;

    public double checkBalance(){
      return balance;  
    }
    
    public double withdrawMoney(double amount){
        if(amount <= balance){
            balance = balance - amount;
            return balance;
        }else{
            throw new InsufficientBalanceException("Insufficient balance");
        }
    }

    public double depositMoney(double amount) throws InvalidAmountException {
        if(amount <= 0){
            throw new InvalidAmountException("Invalid amount");
        }
        balance = balance + amount;
        return balance;
    }
    public double exit(){
        System.out.println("Thank you for using the ATM Application!");
        return balance;
    }
    public void start() {
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("ATM Menu:");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Deposit Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();


        }
    }
}