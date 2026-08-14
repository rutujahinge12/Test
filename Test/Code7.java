import java.util.Scanner;

public class Code7 {
    static boolean checkPalindrome(String str) {
        String rev = "";
        for (int i=str.length() - 1; i>=0;i--) {
            rev = rev + str.charAt(i);
        }
        if (str.equals(rev)) {
            return true;
        }
        else{
            return false;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        if (checkPalindrome(str)){
            System.out.println("String is Palindrome");
        }
        else {
            System.out.println("String is not Palindrome");
        }
    }
}