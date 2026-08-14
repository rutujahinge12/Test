import java.util.Scanner;

public class Code6 {
    static void reverse(int[] arr){
        for (int i=arr.length - 1;i>=0;i--) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");

        for (int i=0;i<n;i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Array in reverse order:");
        reverse(arr);
    }
}