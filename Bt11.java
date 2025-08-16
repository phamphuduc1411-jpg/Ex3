
package excise3;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;


public class Bt11 {
    public static void EnterAndDisplayStudentInfo() throws ParseException {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        System.out.print("Enter student ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter full name: ");
        String fullName = scanner.nextLine();

        System.out.print("Enter birthday (dd/MM/yyyy): ");
        String dateStr = scanner.nextLine();
        Date birthday = sdf.parse(dateStr);

        System.out.print("Enter major: ");
        String major = scanner.nextLine();

        System.out.print("Enter GPA: ");
        float gpa = Float.parseFloat(scanner.nextLine());

        // Gọi hàm hiển thị
        DisplayStudentInfo(id, fullName, birthday, major, gpa);
    }

    // Hàm hiển thị thông tin sinh viên
    public static void DisplayStudentInfo(String id, String fullName, Date birthday, String major, float gpa) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("\n=== Student Information ===");
        System.out.println("ID: " + id);
        System.out.println("Full Name: " + fullName);
        System.out.println("Birthday: " + sdf.format(birthday));
        System.out.println("Major: " + major);
        System.out.println("GPA: " + gpa);
    }

    // Hàm main
    public static void main(String[] args) throws ParseException {
        EnterAndDisplayStudentInfo();
    }
}

