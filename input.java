import java.util.Scanner;
public class input {
    public static void main (String[] args){
        Scanner a = new Scanner(System.in);
        System.out.print(".....STUDENT DATA ENTRY PLATFORM.....\n");
        System.out.print("ENTER YOUR NAME: ");
        String name = a.nextLine();
        System.out.print("ENTER YOUR SAP ID: ");
        int sapId = a.nextInt();
        System.out.print("ENTER YOUR AGE: ");
        int age = a.nextInt();
        System.out.print("ENTER YOUR SEMESTER: ");
        int semester = a.nextInt();
        System.out.print("ENTER YOUR SECTION NUMBER: ");
        int section = a.nextInt();
        System.out.print("ENTER YOUR SUBJECTS: ");
        int subjects = a.nextInt();
        System.out.print("ENTER YOUR OOPS MARKS: ");
        int marksOop = a.nextInt();
        System.out.print("ENTER YOUR DSA MARKS: ");
        int marksDsa = a.nextInt();
        System.out.print("ENTER YOUR DB MARKS: ");
        int marksDb = a.nextInt();

        System.out.print("\n");

        System.out.print("FOR STUDENT-02");
        System.out.print("\n");
        System.out.print("ENTER YOUR NAME: ");
        String name_x = a.nextLine();
        System.out.print("ENTER YOUR SAP ID: ");
        int sapId_2 = a.nextInt();
        System.out.print("ENTER YOUR AGE IS: ");
        int age_2 = a.nextInt();
        System.out.print("ENTER YOUR SEMESTER IS: ");
        int semester_2 = a.nextInt();
        System.out.print("ENTER YOUR SECTION: ");
        int section_2 = a.nextInt();
        System.out.print("ENTER YOUR SUBJECTS: ");
        int subjects_2 = a.nextInt();
        System.out.print("ENTER YOUR OOPS MARKS: ");
        int marksOop_2 = a.nextInt();
        System.out.print("ENTER YOUR DSA MARKS: ");
        int marksDsa_2 = a.nextInt();
        System.out.print("ENTER YOUR DB MARKS: ");
        int marksDb_2 = a.nextInt();
        a.close();

        System.out.print("\n");

        System.out.print("...STUDENT-01 INFORMATION...\n");
        System.out.print("NAME: " + name + "\n");
        System.out.print("SAP ID: " + sapId + "\n");
        System.out.print("AGE: " + age + "\n");
        System.out.print("SEMESTER: " + semester + "\n");
        System.out.print("SECTION: " + section + "\n");
        System.out.print("SUBJECTS: "+ subjects + "\n");
        System.out.print("OOPS MARKS: " + marksOop + "\n");
        System.out.print("DSA MARKS: " + marksDsa + "\n");
        System.out.print("DB MARKS: " + marksDb + "\n");

        System.out.print("\n");

        System.out.print("...STUDENT-02 INFORMATION...\n");
        System.out.print("NAME: " + name_x + "\n");
        System.out.print("SAP ID: " + sapId_2 + "\n");
        System.out.print("AGE: " + age_2 + "\n");
        System.out.print("SEMESTER: " + semester_2 + "\n");
        System.out.print("SECTION: " + section_2 + "\n");
        System.out.print("SUBJECT: " + subjects_2 + "\n");
        System.out.print("OOPS MARKS: " + marksOop_2 + "\n");
        System.out.print("DSA MARKS: " + marksDsa_2 + "\n");
        System.out.print("DB MARKS: " + marksDb_2 + "\n");



    }
    
}
