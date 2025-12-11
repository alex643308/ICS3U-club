import java.util.Scanner;
import java.util.ArrayList;
public class Main{
    public static void main(String[]args) {
        Scanner scanner = new Scanner(System.in);
        String[] name = new String[3];
        String[] role = new String[3];
        int[] grade = new int[3];
        System.out.print("Club name: ");
        String club = scanner.nextLine();
        ArrayList<String> students = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            System.out.println("input students name: ");
            name[i] = scanner.nextLine();
            System.out.println("input students roles: ");
            role[i] = scanner.nextLine();
            System.out.println("input students grades: ");
            grade[i] = scanner.nextInt();
            scanner.nextLine();
            students.add(name[i] + " (Grade " + grade[i] + ", " + role[i] + ")");
        }
        System.out.println(club +" club, members:");
                for(String s : students) {
                    System.out.println(s);

                }


        }

    }