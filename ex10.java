import java.util.Scanner;
public class ex10 {
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        int h= Integer.parseInt(scanner.nextLine());
        int dong_dau= h-1;
        int so_dong_giua=h-2;
        for(int z=0; z <dong_dau;z++){
            System.out.print(" ");
        }
        System.out.println("*");

        for(int i=0;i<so_dong_giua;i++)
        {
            for(int j=so_dong_giua-i; j>0;--j){
                System.out.print(" ");
            }
            System.out.print("*");
            for(int z=1; z <= 2*i+1;z++){
                System.out.print(" ");
            }
            System.out.println("*");
        }
        for(int i=0; i<=(h-1)*2;i++)
        {
            System.out.print("*");
        }

    }
}
