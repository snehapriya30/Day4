import java.util.Scanner;

class Task7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int arr[] = {2, 4, 6, 8, 10};
        int n = arr.length;

        int prefix[] = new int[n];

        prefix[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        System.out.println("Enter number of queries:");
        int q = sc.nextInt();

        for (int i = 0; i < q; i++) {

            System.out.println("Enter L and R:");

            int l = sc.nextInt();
            int r = sc.nextInt();

            int sum;

            if (l == 0) {
                sum = prefix[r];
            } else {
                sum = prefix[r] - prefix[l - 1];
            }

            System.out.println("Sum = " + sum);
        }
    }
}