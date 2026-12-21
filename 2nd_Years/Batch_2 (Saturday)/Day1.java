
public class Day1 {
    public static void main(String[] args) {

        // // ================= Positive, Negative or 0 ================= //
        // int n = 67;

        // if (n > 0)
        //     System.out.println(n + " is a Positive number.");
        // else if (n < 0)
        //     System.out.println(n + " is a Negative number.");
        // else
        //     System.out.println(n + " is 0.");

        // // ================= Positive, Negative or 0 ================= //

        // // ================= Reverse Integer (LeetCode 7) ================= //

        // class Solution {
        // public int reverse(int x) {
        // int revNum = 0;
        // while (x != 0) {
        // int digit = x % 10;

        // if (revNum > Integer.MAX_VALUE / 10 || revNum < Integer.MIN_VALUE / 10)
        // return 0;

        // revNum = (revNum * 10) + digit;
        // x /= 10;
        // }

        // return revNum;

        // }
        // }
        // // ================= Reverse Integer (LeetCode 7) ================= //
        // // ================= Palindrome Number (LeetCode 9) ================= //
        // class Solution {
        // public boolean isPalindrome(int x) {

        // int dup = x;
        // int revNum = 0;

        // while (dup > 0) {
        // int digit = dup % 10;
        // revNum = (revNum * 10) + digit;
        // dup /= 10;
        // }

        // return revNum == x;
        // // return true ? revNum == x : false;

        // }
        // }
        // // ================= Palindrome Number (LeetCode 9) ================= //
        // // ================= Electricity Bill Calculator ================= //

        // int units = 500;
        // int totalBill = 0;

        // if (units < 100)
        // totalBill = units * 2;

        // else if (units > 100 && units < 200)
        // totalBill = (100 * 2) + ((units - 100) * 3);

        // else if (units > 200 && units < 400)
        // totalBill = (100 * 2) + (100 * 3) + ((units - 100 - 100) * 5);

        // else
        // totalBill = (100 * 2) + (100 * 3) + (200 * 5) + ((units - 100 - 100 - 200) *
        // 7);

        // System.out.println("Electricity Bill = Rs " + totalBill);

        // // ================= Electricity Bill Calculator ================= //

        // // ================= Electricity Bill Calculator ================= //

        // int units = 500;
        // int totalBill = 0;

        // if (units < 100)
        // totalBill = units * 2;

        // else if (units > 100 && units < 200)
        // totalBill = (200) + ((units - 100) * 3);

        // else if (units > 200 && units < 400)
        // totalBill = (500) + ((units - 100 - 100) * 5);

        // else
        // totalBill = (1500) + ((units - 100 - 100 - 200) * 7);

        // System.out.println("Electricity Bill = Rs " + totalBill);

        // // ================= Electricity Bill Calculator ================= //

        // // ================ ============== //

        // int age = 89;

        // if (age >= 18) {
        // if (age > 60)
        // if (age >= 80)
        // System.out.println("Super Senior Citizen");
        // else
        // System.out.println("Senior Citizen");
        // else
        // System.out.println("ADULT");
        // } else
        // System.out.println("MINOR");

        // // ================ ============== //
            // // ================ ============== //
            
            // int marks = 60;
            // char grade = '-';
            // if (marks >= 90 && marks <= 100)
            //     grade = 'A';
            // else if (marks >= 80 && marks < 90)
            //     grade = 'B';
            // else if (marks >= 70 && marks < 80)
            //     grade = 'C';
            // else
            //     grade = 'F';

            // System.out.println(grade);
            
            // // ================ ============== //
            // // ================ ARMSTRONG Number ============== //
            
            int n = 370;
            int temp = n;
            int dup = n;

            int res = 0;

            int count = 0;

            while(temp != 0) {
                int digit = temp % 10;   // 1
                count++;                 // 3
                temp /= 10;              // 0
            }

            while(dup != 0) {
                int digit = dup % 10;
                res += Math.pow(digit, count);
                dup /= 10;
            }

            System.out.println(n == res);



            // // ================ ARMSTRONG Number ============== //



    }

}
