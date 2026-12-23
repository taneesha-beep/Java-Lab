package mpjass2;

import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

abstract class CloudService {
    String userName;
    int usageUnits;

    CloudService(String userName, int usageUnits) {
        this.userName = userName;
        this.usageUnits = usageUnits;
    }

    abstract void showServiceType();
}

// interface
interface Billable {
    double calculateBill();
}

// inheritance + interface 
class StorageService extends CloudService implements Billable {

    StorageService(String userName, int usageUnits) {
        super(userName, usageUnits);
    }

    public void showServiceType() {
        System.out.println("service type: cloud storage");
    }

    public double calculateBill() {
        return usageUnits * 5.0; // 5ruppees per unit
    }
}


public class mpjass2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("enter user name: ");
        String name = sc.nextLine();

        System.out.print("enter storage usage units: ");
        int units = sc.nextInt();

        StorageService service = new StorageService(name, units);

        service.showServiceType();
        double bill = service.calculateBill();

        System.out.println("user name: " + name);
        System.out.println("usage units: " + units);
        System.out.println("total bill: ₹" + bill);

        // file i/o
        try {
            FileWriter fw = new FileWriter("cloud_report.txt");
            fw.write("cloud usage report\n");
            fw.write("user name: " + name + "\n");
            fw.write("service type: cloud storage\n");
            fw.write("usage units: " + units + "\n");
            fw.write("total bill: ₹" + bill + "\n");
            fw.close();

            System.out.println("cloud usage report generated successfully.");
        } catch (IOException e) {
            System.out.println("error writing file.");
        }

        sc.close();
    }
}
