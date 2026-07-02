import java.util.Random;
import java.util.Scanner;

public class HeadsOrTails{

    public static void main(String[] args){

        int cnt_H = 0;
        int cnt_T = 0;
        int x;

        System.out.println("Who are you?");
        System.out.print("> ");

        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();

        System.out.println("Hello, " + name + "!");

        System.out.println("Tossing a coin...");

        Random rand = new Random();

        for(int i=1; i<4; i++){

            x = rand.nextInt(2);

            if(x == 0){

                System.out.println("Round " + i + ": Heads");
                cnt_H++;
            }else{

                System.out.println("Round " + i + ": Tails");
                cnt_T++;
            }
        }

        System.out.println("Heads: " + cnt_H + ", Tails: " + cnt_T);

        if(cnt_H > cnt_T){

            System.out.println(name + " won!");
        }else{

            System.out.println(name + " lost");
        }
    }
}