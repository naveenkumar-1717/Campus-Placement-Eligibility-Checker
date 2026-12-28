import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double minCGPA = 7.0;
        int maxArrears = 0;
        int minAptitude = 60;

        System.out.println("===== CAMPUS PLACEMENT ELIGIBILITY CHECKER =====");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter CGPA: ");
        double cgpa = sc.nextDouble();

        System.out.print("Enter Number of Arrears: ");
        int arrears = sc.nextInt();

        System.out.print("Enter Aptitude Score: ");
        int aptitude = sc.nextInt();

        System.out.println("\n========== ELIGIBILITY RESULT ==========");

        System.out.println("Student Name: " + name);
        System.out.println("CGPA: " + cgpa);
        System.out.println("Arrears: " + arrears);
        System.out.println("Aptitude Score: " + aptitude);

        if (cgpa >= minCGPA &&
            arrears <= maxArrears &&
            aptitude >= minAptitude) {

            System.out.println("\nStatus: ELIGIBLE");
            System.out.println("Congratulations! You can apply.");

        } else {

            System.out.println("\nStatus: NOT ELIGIBLE");
            System.out.println("You do not meet the company criteria.");

        }

        sc.close();
    }
}