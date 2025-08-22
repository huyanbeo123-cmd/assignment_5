import java.util.Scanner;
import java.util.Random;
public class ex11 {
    public static void main(String[] args){
        Random rand=new Random();
        int tries=0;
        int sum=1;
        while(sum!=0){
            int dice1=rand.nextInt(6)+1;
            int dice2=rand.nextInt(6)+1;
            sum=dice1-dice2;
            System.out.println(dice1 + " and " + dice2);
            tries++;

        }
        System.out.println("You rolled doubles after " + tries +" tries");
    }
}
