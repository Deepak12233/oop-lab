import java.util.Scanner;

interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    String vehicleNumber;
    String vehicleType;
    int parkingHours;

    VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {
    TwoWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Two Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 20.0;
        } else {
            return (2 * 20.0) + ((parkingHours - 2) * 10.0);
        }
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber + " | Type: " + vehicleType + " | Hours: " + parkingHours + " | Total Charge: Rs. " + calculateCharge());
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {
    FourWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Four Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 50.0;
        } else {
            return (2 * 50.0) + ((parkingHours - 2) * 30.0);
        }
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber + " | Type: " + vehicleType + " | Hours: " + parkingHours + " | Total Charge: Rs. " + calculateCharge());
    }
}

public class ParkingDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Two Wheeler Number: ");
        String twNum = sc.nextLine();
        System.out.print("Enter Parking Hours: ");
        int twHours = sc.nextInt();
        sc.nextLine();

        System.out.print("\nEnter Four Wheeler Number: ");
        String fwNum = sc.nextLine();
        System.out.print("Enter Parking Hours: ");
        int fwHours = sc.nextInt();

        ParkingCharge pc;

        System.out.println("\n--- Parking Receipts ---");
        pc = new TwoWheeler(twNum, twHours);
        pc.displayParkingDetails();

        pc = new FourWheeler(fwNum, fwHours);
        pc.displayParkingDetails();

        sc.close();
    }
}

