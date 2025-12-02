import java.util.Scanner;

public class Main {

    private int savedpin = 1234;
    private int balance = 5000;
    void deposit(Scanner sc){
        System.out.println("Please enter amount to be deposited");
        int deposit = sc.nextInt();
        if(deposit<0){
            System.out.println("Amount cannot be negative");
        }else{
            balance += deposit;
            System.out.println("Thank you");
        }
    }



    void withdrawal(Scanner sc){
        System.out.print("please enter how much you want to withdraw -");
        int amount = sc.nextInt();
        if(amount>balance){
            System.out.println("insufficient balance");
        }else{
            balance -= amount;
            System.out.println("Here is your amount -₹"+amount);
            System.out.println("Balance -₹" + balance);
        }
      
    }
    void checkbalance(){
    System.out.println("Available balance " + balance);
    }
    

    void password(int p,Scanner sc){
        if(p == savedpin){
            System.out.println("Welcome to your account!");
        }else{
            System.out.println("incorrect pin");
            return;
        }
        boolean correctpin = true;
        while(correctpin==true){
            System.out.println("please select your option!");
            System.out.println("1.withdrawl");
            System.out.println("2.check balance");
            System.out.println("3.deposit");
            System.out.println("4.exit");
            
            int choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                    
                    withdrawal(sc);
                    break;
                 
                case 2:
                    checkbalance();
                    break;
                    
                case 3:
                    deposit(sc);
                    break;

                case 4:
                    System.out.println("Thank you");
                    correctpin=false;
                    break;
            
                
            }
        }
    }
    
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to icici bank");
        System.out.println("please enter your pin");
        int enteredpin = sc.nextInt();
        Main atm = new Main();
        atm.password(enteredpin,sc);
    }


}
