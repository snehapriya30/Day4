import java.util.Scanner;

class Task8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int arr[] = {2, 4, 6, 8, 10};
        int n = arr.length;

        System.out.println("Enter index:");
        int index = sc.nextInt();

        System.out.println("Enter new value:");
        int value = sc.nextInt();

        // Update array
        arr[index] = value;

        // Rebuild prefix sum
        int prefix[] = new int[n];

        prefix[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        System.out.println("Updated Array:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println("\nPrefix Sum:");

        for (int i = 0; i < n; i++) {
            System.out.print(prefix[i] + " ");
        }

        System.out.println("\nEnter L and R:");

        int l = sc.nextInt();
        int r = sc.nextInt();

        int sum;

        if (l == 0) {
            sum = prefix[r];
        } else {
            sum = prefix[r] - prefix[l - 1];
        }

        System.out.println("Range Sum = " + sum);
    }
}