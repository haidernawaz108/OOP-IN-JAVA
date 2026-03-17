import java.util.Scanner;
public class task1 {
    public static void main(String[] args){
        Scanner a = new Scanner(System.in);
        System.out.print("ENTER THREE NUMBERS....\n");
        System.out.print("ENTER 1ST NUMBER: ");
        int x = a.nextInt();
        System.out.print("ENTER 2ND NUMBER: ");
        int y = a.nextInt();
        System.out.print("ENTER 3RD NUMBER: ");
        int z = a.nextInt();
        System.out.print("SUM IS: " + (x + y + z) + "\n");
        System.out.print("DIFFERENCE IS: " + (x - y - z) + "\n");
        System.out.print("PRODUCT IS: " + (x * y * z) + "\n");
        System.out.print("DIVISION IS: " + ((x / y)/z) + "\n");
        a.close();
    }
    
}
