import java.util.Scanner;
public class task3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("MARKS CALCULATOR FOR 5 SUBJECTS.....\n");
        System.out.print("ENTER MARKS FOR SUBJECT-01: ");
        int a = sc.nextInt();
        System.out.print("ENTER MARKS FOR SUBJECT-02: ");
        int b = sc.nextInt();
        System.out.print("ENTER MARKS FOR SUBJECT-03: ");
        int c = sc.nextInt();
        System.out.print("ENTER MARKS FOR SUBJECT-04: ");
        int d = sc.nextInt();
        System.out.print("ENTER MARKS FOR SUBJECT-05: ");
        int e = sc.nextInt();
        int totalMarks = a + b + c + d + e;
        System.out.print("YOUR TOTAL MARKS ARE: " + (totalMarks));
        sc.close();
    }
    
}
