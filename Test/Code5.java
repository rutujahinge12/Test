import java.util.Scanner;

public class Code5 {
    static int countFour(int[] arr){
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i] ==4){
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");

        for (int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int result = countFour(arr);
        System.out.println("Frequency of 4 = " + result);
    }
}