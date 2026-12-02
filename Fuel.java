import java.util.Scanner;
public class Fuel {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter distance travalled in kms:");
    int dis=sc.nextInt();
    System.out.println("Enter Milage:");
    int Milage=sc.nextInt();
    System.out.println("Enter fuel prize:");
    int fuel_prize=sc.nextInt();

    float fuel_required=dis/Milage;
    float totalcostfuelcost=fuel_required*fuel_prize;
    System.out.println("Total cost of fuel:"+totalcostfuelcost);
    }
}
