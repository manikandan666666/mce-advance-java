package edu.mce.gugan.mobileshop;

import edu.mce.gugan.mobileshop.services.MobileService;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        MobileService service = new MobileService();
        Scanner scan = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1.Create  2.View  3.Update  4.Delete  0.Exit");
            choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {
                case 1 -> service.createMobile();
                case 2 -> service.readMobiles();
                case 3 -> service.updateMobile();
                case 4 -> service.deleteMobile();
                case 0 -> System.out.println("Exit");
                default -> System.out.println("Invalid choice");
            }

        } while (choice != 0);
    }
}
