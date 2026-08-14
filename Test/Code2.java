import java.util.Scanner;

public class Code2 {
    static double calculateBill(int units) {
        double bill;
        if(units<= 100){
            bill =units*5.5;
        }
        else if (units<=200) {
            bill = units*6.5;
        }
        else if (units<=300) {
            bill = units*7.5;
        }
        else{
            bill = units*8.5;
        }
        bill = bill+100;
        return bill;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter electricity units: ");
        int units = sc.nextInt();

        double total = calculateBill(units);

        System.out.println("Total Electricity bill = rs " + total);
    }
}