import java.util.Scanner;
public class calorie_count {
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);

        String food1,food2;
        int kcal1,kcal2;

        System.out.print("Enter Food 1 : ");
        food1 = scanner.nextLine();

        System.out.print("Enter kcal for "+food1+ " : ");
        kcal1 = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Enter Food 2 : ");
        food2 = scanner.nextLine();

        System.out.print("Enter kcal for food "+food2+ " : ");
        kcal2 = scanner.nextInt();

        System.out.println("1. " + food1 + " = " + kcal1 + " calories ");
        System.out.println("2. " + food2 + " = " + kcal2 + " calories ");

        int result = kcal1 + kcal2;
        System.out.print("Total calories are : " + result);

        scanner.close();
    }
}
