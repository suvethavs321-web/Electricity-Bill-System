import java.util.Scanner;


public class ElectricityBill {


    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);


        int choice;


        do {


            System.out.println("\n===== ELECTRICITY BILL SYSTEM =====");
            System.out.println("1. Calculate Electricity Bill");
            System.out.println("2. Exit");


            System.out.print("Enter your choice: ");
            choice = sc.nextInt();


            switch (choice) {


                case 1:


                    int customerId;
                    String customerName;
                    int previousReading;
                    int currentReading;
                    int units;


                    double bill = 0;
                    double totalBill;


                    System.out.print("Enter Customer ID: ");
                    customerId = sc.nextInt();


                    if (customerId <= 0) {
                        System.out.println("Invalid Customer ID!");
                        continue;
                    }


                    sc.nextLine();


                    System.out.print("Enter Customer Name: ");
                    customerName = sc.nextLine();


                    System.out.print("Enter Previous Reading: ");
                    previousReading = sc.nextInt();


                    System.out.print("Enter Current Reading: ");
                    currentReading = sc.nextInt();


                    if (previousReading < 0 ||
                        currentReading < previousReading) {


                        System.out.println("Invalid Meter Reading!");
                        continue;
                    }


                    units = currentReading - previousReading;


                    if (units == 0) {


                        System.out.println("No electricity consumption.");
                        continue;


                    }


                    if (units <= 100) {


                        bill = units * 2;


                    }
                    else if (units <= 200) {


                        bill = (100 * 2) +
                               ((units - 100) * 3);


                    }
                    else if (units <= 300) {


                        bill = (100 * 2) +
                               (100 * 3) +
                               ((units - 200) * 5);


                    }
                    else {


                        bill = (100 * 2) +
                               (100 * 3) +
                               (100 * 5) +
                               ((units - 300) * 7);


                    }


                    totalBill = bill + 50;


                    System.out.println("\n===== ELECTRICITY BILL =====");


                    System.out.println("Customer ID: " + customerId);
                    System.out.println("Customer Name: " + customerName);
                    System.out.println("Previous Reading: " + previousReading);
                    System.out.println("Current Reading: " + currentReading);
                    System.out.println("Units Consumed: " + units);
                    System.out.println("Energy Charge: Rs. " + bill);
                    System.out.println("Fixed Charge: Rs. 50");
                    System.out.println("Total Bill: Rs. " + totalBill);


                    System.out.println("============================");


                    break;


                case 2:


                    System.out.println("Thank you for using Electricity Bill System!");
                    break;


                default:


                    System.out.println("Invalid Choice! Try Again.");


            }


        } while (choice != 2);


        sc.close();


    }
}
