import java.util.Scanner;

public class act2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number to search: ");
        int d = sc.nextInt();

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int index = -1;

        for (int i = 0; i < n; i++) {
            if (a[i] == d) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println(d + " is positioned at index " + index);
        } else {
            System.out.println(-1);
        }

        sc.close();
    }
}