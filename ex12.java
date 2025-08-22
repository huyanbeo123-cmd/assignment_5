import java.util.Scanner;
public class ex12 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int n= Integer.parseInt(scanner.nextLine());
        int check=0;
        for(int i=1;i<= Math.sqrt(n);i++)
        {
            if (n % i == 0) {
                check++;
            }
        }
        if(check>=2)
            System.out.println(n + " is not a prime number.");
        else
            System.out.println(n + " is a prime number. ");
    }
}
