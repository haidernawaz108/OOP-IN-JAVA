import java.util.Scanner;
public class task4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("GRADE CHECKING BY YOUR MARKS....\n");
        System.out.print("POLICY IS AS UNDER...\n");
        System.out.print("90 to 100 -> A+\n");
        System.out.print("80 to 89 -> A\n");
        System.out.print("70 to 79 -> B\n");
        System.out.print("60 to 69 -> C\n");
        System.out.print("50 to 59 -> D\n");
        System.out.print("BELOW 50 IS FAIL\n");
        System.out.print("ENTER YOUR MARKS: ");
        int marks = sc.nextInt();
        if (marks >= 50 && marks < 60){
            System.out.print("CONGRATULATIONS!!!\n");
            System.out.print("YOU GOT GRADE D HAVING MARKS " + marks);
        } 
        else if (marks >= 60 && marks < 70){
            System.out.print("CONGRATULATIONS!!!\n");
            System.out.print("YOU GOT GRADE C HAVING MARKS " + marks);
        }
        else if (marks >= 70 && marks < 80){
            System.out.print("CONGRATULATIONS!!!\n");
            System.out.print("YOU GOT GRADE B HAVING MARKS " + marks);
        }
        else if (marks >= 80 && marks < 90){
            System.out.print("CONGRATULATIONS!!!\n");
            System.out.print("YOU GOT GRADE A HAVING MARKS " + marks);
        }
        else if (marks >= 90 && marks <= 100){
            System.out.print("CONGRATULATIONS!!!\n");
            System.out.print("YOU GOT GRADE A+ HAVING MARKS " + marks);
        }
        else if (marks >= 0 && marks < 50){
            System.out.print("OOPS!!!\n");
            System.out.print("YOU GOT GRADE F HAVING MARKS " + marks + "\n");
            System.out.print("BETTER LUCK NEXT TIME....");
        }
        else {
            System.out.print("INVALID INPUT...");
        }
        sc.close();
    }
    
}
