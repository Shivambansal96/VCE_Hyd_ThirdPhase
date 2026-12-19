
public class Day1 {
    public static void main(String[] args) {
        // System.out.println("Hello Students !!!");

        // // ========== Electricity Bill Calculator (Method 1) ========== //
        // int units = 500;
        // int totalBill = 0;

        // if (units <= 100) {
        // totalBill = (units * 2); // 200
        // } else if (units > 100 && units <= 200) {
        // totalBill = (100 * 2) + ((units - 100) * 3);
        // }

        // else if (units > 200 && units <= 400) {
        // totalBill = (100 * 2) + (100 * 3) + ((units - 200) * 5);
        // }

        // else {
        // totalBill = (100 * 2) + (100 * 3) + (200 *5) + ((units - 400) * 7);
        // }

        // System.out.println(totalBill);

        // // ========== Electricity Bill Calculator ========== //
        // // ========== Electricity Bill Calculator (Method 1) ========== //
        // int units = 500;
        // int totalBill = 0;

        // if (units <= 100) {
        //     totalBill = (units * 2); // 200
        // } else if (units > 100 && units <= 200) {
        //     totalBill = 200 + ((units - 100) * 3);
        // }

        // else if (units > 200 && units <= 400) {
        //     totalBill = 500 + ((units - 200) * 5);
        // }

        // else {
        //     totalBill = 1500 + ((units - 400) * 7);
        // }

        // System.out.println(totalBill);

        // // ========== Electricity Bill Calculator ========== //

        // ========== Electricity Bill Calculator (Method 1) ========== //
        int units = 500;
        int totalBill = 0;

        if (units <= 100) {
            totalBill = (units * 2); // 200
        } else if (units <= 200) {
            totalBill = 200 + ((units - 100) * 3);
        }

        else if (units <= 400) {
            totalBill = 500 + ((units - 200) * 5);
        }

        else {
            totalBill = 1500 + ((units - 400) * 7);
        }

        System.out.println(totalBill);

        // ========== Electricity Bill Calculator ========== //


        // int age = 68;

        // if(age >= 18) {
        //     System.out.println("Adult");
        // }
        // else if(age >= 60) {
        //     System.out.println("Senior Citizen");
        // }
        // else {
        //     System.out.println("Minor");
        // }

        int marks = 40;
        if(marks >= 90 && marks < 100) {
            System.out.println("A");
        }

        else if(marks >= 80) {
            System.out.println("B");
        }

        else if(marks >= 70) {
            System.out.println("C");
        }

        else {
            System.out.println("F");
        }




    }
}