import java.util.Scanner;

public class Code3 {
    static int sum(int num){
        int sum =0;

        while(num>0){
            int rem=num%10;
            sum=sum+rem;
            num=num/10;
        }
        return sum;
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a three digit number: ");
        int num = sc.nextInt();
        int result = sum(num);
        System.out.println("Sum of digits = " + result);
    }
}