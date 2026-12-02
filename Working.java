import java.util.Scanner;
public class Working {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter login hour:");
        int login_hour = sc.nextInt();
        System.out.println("Enter login minute:");
        int login_min = sc.nextInt();
        System.out.println("Enter logout hour:");
        int logout_hour = sc.nextInt();
        System.out.println("Enter logout minute:");
        int logout_min = sc.nextInt();

        int login=login_hour*60+login_min;
        int logout=logout_hour*60+logout_min;
        if (logout<login) {
            logout += 12* 60;
        }
        int total = logout - login;
        int hours = total / 60;
        int minutes = total % 60;
        System.out.println("Total Working Hours: " + hours + " hours " + minutes + " minutes");
    }
}