package edu.mce.gugan.mobileshop.services;

import edu.mce.gugan.mobileshop.models.Mobile;
import edu.mce.gugan.mobileshop.repositories.MobileRepository;

import java.util.List;
import java.util.Scanner;

public class MobileService {

    private final MobileRepository repo = new MobileRepository();
    private final Scanner scan = new Scanner(System.in);

    public void createMobile() {
        Mobile m = new Mobile();

        System.out.print("Brand: ");
        m.setBrand(scan.nextLine());

        System.out.print("Model: ");
        m.setModel(scan.nextLine());

        System.out.print("Year: ");
        m.setYearLaunched(scan.nextInt());

        System.out.print("Price: ");
        m.setPrice(scan.nextDouble());
        scan.nextLine();

        System.out.println(
                repo.createMobile(m) > 0
                        ? "Mobile added successfully"
                        : "Failed to add mobile"
        );
    }

    public void readMobiles() {
        List<Mobile> list = repo.readMobiles();
        for (Mobile m : list) {
            System.out.println(m);
        }
    }

    public void updateMobile() {
        Mobile m = new Mobile();

        System.out.print("ID: ");
        m.setId(scan.nextLong());
        scan.nextLine();

        System.out.print("Brand: ");
        m.setBrand(scan.nextLine());

        System.out.print("Model: ");
        m.setModel(scan.nextLine());

        System.out.print("Year: ");
        m.setYearLaunched(scan.nextInt());

        System.out.print("Price: ");
        m.setPrice(scan.nextDouble());
        scan.nextLine();

        System.out.println(
                repo.updateMobiles(m) > 0
                        ? "Updated successfully"
                        : "Update failed"
        );
    }

    public void deleteMobile() {
        System.out.print("ID: ");
        Long id = scan.nextLong();
        scan.nextLine();

        System.out.println(
                repo.deleteMobiles(id) > 0
                        ? "Deleted successfully"
                        : "Delete failed"
        );
    }
}
