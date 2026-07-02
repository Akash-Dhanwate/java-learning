import java.util.*;
public class calculator {
    static void add(int god , Scanner sc){
        // Scanner first1 = new Scanner(System.in);
        System.out.print("First No :");
        int first = sc.nextInt();
        // Scanner second2 = new Scanner(System.in);
        System.out.print("Second No :");
        int second = sc.nextInt();
        switch (god){
            case 1:
                int Total;
                String godchoice = " + ";
                Total = first + second;
                System.out.println(first + godchoice + second + " = " + Total);
            break;
            case 2:
                String sub = " - ";
                Total = first - second;
                System.out.println(first + sub + second + " = " + Total);
            break;
            case 3:
                String mul = " * ";
                Total = first * second;
                System.out.println(first + mul + second + " = " + Total);
            break;
            case 4:
                while(true){
                    if (second == 0){
                        System.out.println("Denominator never Zero");
                    } else {
    
                        Total = first / second;
                        String divd = " / ";
                        System.out.println(first + divd + second + " = " + Total);
                        break;
                    }
                }
        }
        System.out.println("ARE YOU DONE @");
    }

    static void calMeth(Scanner sc){
        System.out.println("===============================");
        System.out.println("============= MENU ============");
        System.out.println(" 1 : ADDITION");
        System.out.println(" 2 : SUBSTRACTION ");
        System.out.println(" 3 : MULTIPLICATION ");
        System.out.println(" 4 : DIVIDE ");
        // Scanner choice = new Scanner(System.in);
        System.out.print("choose options :");
        int choices = sc.nextInt();
        switch(choices){
            case 1:
                System.out.println("ADDITION");
                add(choices , sc);
            break;
            case 2:
                System.out.println("SUSTRACTION");
                add(choices , sc );
            break;
            case 3:
                System.out.println("MULTIPLICATION");
                add(choices , sc);
            break;
            case 4:
                System.out.println("DIVIDATION");
                add(choices , sc);
            break;
            default : System.out.println("You make some mistake @");
            break;
        }
    }
    public static void main (String[] args){
        System.out.println("=========== CALACULATOR PROGRAMME =============");
        Scanner sc = new Scanner(System.in);
        while(true){
            calMeth(sc);
            System.out.print("DO YOU WANT TO CONTINUE ..@ ( 1 | 0 ) : ");
            int ch = sc.nextInt();
            if (ch == 1){
                calMeth(sc);
            } else {
                break;
            }
            
        }
        sc.close();
    }
}
