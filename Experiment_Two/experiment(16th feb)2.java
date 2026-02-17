import java.util.*;

public class GradeProg {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        try {

            System.out.print("Enter name: ");
            String n = s.nextLine();

            System.out.print("Enter marks: ");
            int m = s.nextInt();

            if (m < 0 || m > 100) {
                throw new Exception("wrong marks");
            }

            String g = "";

            if (m >= 90) {
                g = "A";
             } else if (m >= 75) {
                g = "B";
            } else if (m >= 60) {
                g = "C";
            } else if (m >= 40) {
                g = "D";
            } else {
                g = "Fail";
            }

         System.out.println("Name: " + n);
     System.out.println("Marks: " + m);
            System.out.println("Grade: " + g);

        }
        catch (Exception e) {
            System.out.println("something went wrong");
        }
        finally {
            System.out.println("done");
            s.close();
        }
    }
}
