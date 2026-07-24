import java.util.Scanner;

public class act1 {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        
        System.out.println("Enter the number of elements in the array: ");
        int n = scn.nextInt();
        
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        
        System.out.println("Enter the "+n+" elements of the array: ");
        for (int i= 0; i<n; i++) {
            int val = scn.nextInt();
            if (val > max) max = val;
            if (val < min) min = val;
        }
        int range = max - min;
        System.out.println("The range or span of the given array: "+ range);
    }
}