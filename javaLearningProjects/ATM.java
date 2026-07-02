import java.util.*;
public class ATM {
    static int id = 122;
    static int currentPin = 7658;
    static int balance = 50000;
    static boolean isRunning = true;
    static Scanner sc = new Scanner(System.in);

    static void printMenu(){
        System.out.println("   1 : Check Balance ");
        System.out.println("   2 : Deposite Money ");
        System.out.println("   3 : Withdraw Money ");
        System.out.println("   4 : Change PIN ");
        System.out.println("   5 : Transaction History ");
        System.out.println("   6 : EXIT ");
    }

    // menu loop

    static void menuLoop(){
        while(isRunning){
            printMenu();
            System.out.print("Choose Option : ");
            int decision = sc.nextInt();
            switch(decision){
                case 1:
                    checkBalance();
                break;
                case 2:
                    depositeMoney();
                break;
                case 3:
                    withdrawMoney();
                break;
                case 4:
                    changePin();
                break;
                case 5:
                    transictionHistory();
                break;
                case 6:
                    exitAtm();
                break;
                default:
                    System.out.println("Something Went Wrong , Try Again");
                break;
            }
        }
    }

    // check balance method 

    static void withdrawMoney(){
        System.out.print("Enter Ammount : ");
        int ammount = sc.nextInt();
        if (ammount <= 0 ){
            System.out.println("Invalid ammount");
            return;
        }
        if (ammount > balance){
            System.out.println("Insuffiecient Balance");
            return;
        }

        balance -= ammount ; 
        System.out.println("Withdrawal Succesfull");
        System.out.println("Remaining Balance " + balance);
    }

    // deposite method 

    static void depositeMoney(){
        System.out.print("Enter Ammount : ");
        double ammount = sc.nextDouble();
        if (ammount <= 0 ){
            System.out.println("Invalid Ammount");
            return;
        }
        balance += ammount ;
        System.out.println("Current Balance : " + balance);

    }

    // change pin method 

    static void changePin(){
        System.out.println("Enter Current PIN : ");
        int newPin = sc.nextInt();
        if (newPin != currentPin){
            System.out.println("Invalid Pin");
            return ;
        }
        System.out.print("Enter New PIN : ");
        int setPin = sc.nextInt();
        currentPin = setPin;
        System.out.println("PIN Changed Succesfully");
    }

    // 
    static boolean login() {
        int chance = 3;
        while (chance > 0 ){
            System.out.print("Enter User ID : " );
            int userid = sc.nextInt();
            System.out.print("Enter PIN : ");
            int Pin = sc.nextInt();
            if (id == userid && currentPin == Pin){
                System.out.println("Login Succesfully " + id);
                return true;
            }
            chance--;
            System.out.println("Incorrect ID or PASS");
            System.out.println("Attempts Left :" + chance);
        }
        return false;
    }
    // check balace method 
    static void checkBalance(){
        System.out.println("Current Balance : " + balance);
    }

    // transiciton history 

    static void transictionHistory(){
        System.out.println("These Feacture current in Progress");
    }

    //exit method 

    static void exitAtm(){
        System.out.println("Thank you for useing ATM ");
        isRunning = false;
    }
    public static void main(String[] args){
        System.out.println("======================================");
        System.out.println("==              ATM                 ==");
        System.out.println("======================================");
        if (login()){
            menuLoop();
        } else {
            System.out.println("\n Too many Failed Attempts");
            System.out.println("Programme Closed ");
        }
        sc.close();
    }
    
}
