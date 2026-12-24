public class Day1 {

    public static boolean happyNum(int n) {
        while (n != 1 && n != 4) {
            int total = 0;

            if (n < 0)
                return false;

            while (n != 0) {
                int digit = n % 10;
                total += digit * digit;
                n /= 10;
            }
            n = total;
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println("DAY 1");

        // // ======= Electricity Bill Calculator ====== //

        // int units = 500;
        // int bill = 0;

        // if (units < 100)
        // bill = units * 2;
        // else if (units < 200)
        // bill = (200) + (units - 100) * 3;
        // else if (units < 400)
        // bill = (300) + (units - 200) * 5;
        // else
        // bill = (1500) + (units - 400) * 7;

        // System.out.println(bill);

        // // ======= Electricity Bill Calculator ====== //
        // ======= Reverse an Integer (LeetCode 7) ====== //
        // ======= Reverse an Integer (LeetCode 7) ====== //
        // // ======= Armstrong Number CHecker ====== //

        // int n = 1634;

        // int temp = n;
        // int count = 0;
        // while (temp != 0) {
        // count++;
        // temp /= 10;
        // }

        // int dummy = n;
        // int revNum = 0;
        // while (dummy != 0) {
        // int digit = dummy % 10;

        // revNum += (int)Math.pow(digit, count);
        // dummy /= 10;

        // }

        // System.out.println(revNum);

        // System.out.println(revNum == n ? "ArmStrong Num" : "NOT ArmStrong Num");

        // // ======= Armstrong Number CHecker ====== //
        // ======= Number of 1 bits (LeetCode 191) ====== //
        // ======= Number of 1 bits (LeetCode 191) ====== //
        // // ======= Water Filling Simulation ====== //

        // int c = 20;
        // int a = 5;
        // int b = 3;

        // int hrs = 0;
        // int totalCapacity = 0;
        // while (totalCapacity < c) {
        // if (hrs % 2 == 1)
        // totalCapacity += a;
        // else
        // totalCapacity += b;
        // hrs++;
        // }

        // System.out.println(hrs);

        // // ======= Water Filling Simulation ====== //
        // ======= Happy Numbers (LeetCode 202) ====== //
        // System.out.println("Happy numbers");
        // System.out.println(happyNum(19));
        // ======= Happy Numbers (LeetCode 202) ====== //
        // ======= Remove Duplicates from Sorted Array (LeetCode 26) ====== //

        // ======= Remove Duplicates from Sorted Array (LeetCode 26) ====== //
        // ======= ytjyrkm ====== //

    }

}
