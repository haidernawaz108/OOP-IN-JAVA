import java.util.Scanner;
public class task2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("THE SYSTEM WILL SHOW YOU WETHER YOU ARE ADULT OR NOT....\n");
        System.out.print("ENTER YOUR AGE: ");
        int age = sc.nextInt();
        if (age >= 18){
            System.out.print("CONGRATULATIONS!!!\n");
            System.out.print("YOU ARE AN ADULT...");
        } else {
            System.out.print("OOOPS!!!\n");
            System.out.print("YOU ARE NOT AN ADULT");
        }
        sc.close();
    }
    
}
