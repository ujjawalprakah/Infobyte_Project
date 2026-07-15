import java.util.ArrayList;
import java.util.Scanner;


public class AtmInterface {

    // User class
    static class User{
        String userId;
        String pin;

        User(String userId, String pin) {
            this.userId = userId;
            this.pin = pin;
        }

        boolean login(String Id, String pin){
            return  this.userId.equals(Id) && this.pin.equals(pin);
        }

    }

    // account class
    static class Account{
        double balance;

        Account(double  balance){
            this.balance = balance;
        }
        void deposit(double amount){
            balance += amount;

        }
        boolean withdraw(double amount){
            if(amount <= balance){
                balance -= amount;
                return true;
            }
            return  false;
        }
        
    }
    // Transaction class
    static class Transaction{
        ArrayList<String> history =new ArrayList<>();
        void add(String record){
            history.add(record);
        }
        void show(){
            if (history.isEmpty()){
                System.out.println("no transactions yet.");
            }
            else{
                for(String h : history){
                    System.out.println(h);
                }
            }
        }

    }
    // Atm operations class
    static class  ATMOperations{
        Account account;
        Transaction transaction = new Transaction();

        public ATMOperations(Account account) {
            this.account = account;
        }
        void deposit(double amount){
            account.deposit(amount);
            transaction.add("deposited:" + amount);
            System.out.println("deposit Successfull");
        }
        void withdraw(double amount){
            if (account.withdraw(amount)){
                transaction.add("withdraw:" + amount);
                System.out.println("withdraw Successfull");
            }
            else{
                System.out.println("Insufficient Blaance");
            }
        }
        void transfer(double amount){
            if (account.withdraw(amount)){
                transaction.add("transferred:" +amount);
                System.out.println("Transfer Successfull");
            }
            else{
                System.out.println("Transfer Failed");
            }
        }

        void showHistory(){
            transaction.show();
        }  
    }

    // Main class
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        User user = new User("admin", "1234");
        Account acc = new Account(10000);
        ATMOperations atm = new ATMOperations(acc);
        System.out.println("==== ATM Interface ====");
        
        System.out.println("Enter User Id: ");
        String id = sc.nextLine();

        System.out.println("Enter pin: ");
        String pin = sc.nextLine();

        if(user.login(id, pin)){
            int choice;

            do { 
                System.out.println("\n1. Transaction History");
                System.out.println("\n2. Withdraw");
                System.out.println("\n3. Deposit");
                System.out.println("\n4. Transfer");
                System.out.println("\n5. Quit");
                System.out.println("Choose options: ");
                choice = sc.nextInt();

                switch(choice){
                    case 1:
                        atm.showHistory();
                        break;
                    case 2:
                        System.out.println("Enter amout: ");
                        atm.withdraw(sc.nextDouble());
                        break;
                    case 3:
                        System.out.println("Enter amout: ");
                        atm.deposit(sc.nextDouble());
                        break;
                    case 4:
                        System.out.println("Enter amount:");
                        atm.transfer(sc.nextDouble());
                        break;
                    case 5:
                        System.out.println("Thank you: ");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }
            } while (choice != 5);

        } else{
            System.out.println("Invalid login!");
        }
        
        sc.close();
   
    }

    
}
