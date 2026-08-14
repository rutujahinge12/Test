import java.util.Scanner;

public class Code4 {
    static void findYoungest(int ram, int shyam, int ajay){
        if (ram < shyam && ram < ajay) {
            System.out.println("Ram is youngest");
        }
        else if (shyam < ram && shyam < ajay) {
            System.out.println("Shyam is youngest");
        }
        else{
            System.out.println("Ajay is youngest");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age of Ram: ");
        int ram = sc.nextInt();

        System.out.print("Enter age of Shyam: ");
        int shyam = sc.nextInt();

        System.out.print("Enter age of Ajay: ");
        int ajay = sc.nextInt();

        findYoungest(ram, shyam, ajay);
    }
}