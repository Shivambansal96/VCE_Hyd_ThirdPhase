import java.util.HashSet;
import java.util.Scanner;

public class Day1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // // =========== Electricity Bill Calculator =========== //
        // System.out.print("Enter the number of units consumed: ");
        // int units = sc.nextInt();
        // int bill = 0;

        // if (units <= 100)
        // bill = units * 2;

        // else if (units <= 200)
        // bill = (200) + ((units - 100) * 3);

        // else if (units <= 400)
        // bill = (500) + ((units - 200) * 5);

        // else
        // bill = (1500) + ((units - 400) * 7);

        // System.out.println("Electricity Bill = " + bill);

        // // =========== Electricity Bill Calculator =========== //

        // =========== Reverse An Integer (LeetCode 7) =========== //

        // =========== Reverse An Integer (LeetCode 7) =========== //
        // // =========== Armstrong Number =========== //

        // int n = 1634;
        // int res = 0;
        // int count = 0;
        // int dummy = n;

        // while(dummy != 0) {
        // count++;
        // dummy /= 10;
        // }

        // int temp = n;

        // while(temp != 0) {
        // int digit = temp % 10;
        // res += (int)Math.pow(digit, count);
        // temp /= 10;
        // }

        // System.out.println(res == n);
        // // =========== Armstrong Number =========== //
        // =========== Number of 1 bits LeetCode 191 =========== //
        // =========== Number of 1 bits LeetCode 191 =========== //
        // // =========== Water Tank Simulation =========== //

        // int c = 20; // Max Capacity
        // int a = 5; // Water filled during ODD hrs
        // int b = 3; // Water filled during EVEN hrs

        // int hrs = 0;
        // int totalCapacity = 0;

        // while (totalCapacity < c) {
        // hrs++;

        // if (hrs % 2 == 0)
        // totalCapacity += b;
        // else
        // totalCapacity += a;
        // }

        // System.out.println(hrs);

        // // =========== Water Tank Simulation =========== //
        // =========== print X pattern =========== //
        // =========== print X pattern =========== //
        // =========== Happy Number =========== //

        int n = 191;

        HashSet<Integer> set = new HashSet<>();
        
        while(n != 1 && !set.contains(n)){
            set.add(n);
            int total = 0;
            
            while(n > 0) {
                int digit = n % 10;
                total += digit * digit;
                n /= 10;
            }
            n = total;
        }
        System.out.println(n == 1);

        
        // =========== Happy Number =========== //

    }
}