import java.util.*;
public class numberGuessGame {
    static void Game(){
        System.out.println("Game has Started..@");
        System.out.println("RULES : ");
        System.out.println(" 1 : You need to select the number between the 1 to 100 ");
        System.out.println(" 2 : if you select the no that is smaller that the guess ");
        System.out.println("     then the program tell that is small or same as for big ");
        System.out.println(" 3 : you need to guss the no as soon as possible");
        Random random = new Random();
        System.out.print("Do you want to play @ (yes == 1 | no == 0 ) : ");
        Scanner sc = new Scanner(System.in);
        int decision = sc.nextInt();
        int RandNo = random.nextInt(100);
        if (decision == 1){
            while(true){
                Scanner bc = new Scanner(System.in);
                System.out.print("Guess the NO : ");
                int guess = bc.nextInt();
                if (guess == RandNo){
                    System.out.println("You Got It Bro@@ ");
                    System.out.print("Do you want to play again ( y == 1 | n == 0) :");
                    Scanner Des = new Scanner(System.in);
                    int des = Des.nextInt();
                    if (des == 1){
                        Game();
                    } else {
                        break;
                    }
                    Des.close();
                }
                else if (guess > RandNo){
                    System.out.println("You guess to BiG ");
                }
                else if (guess < RandNo){
                    System.out.println("You guess to Small ");
                }
            }
            
        }
        sc.close();
    }
    public static void main(String[] args ){
        System.out.println("Number Gussing Game");
        Game();
    }
    
}
