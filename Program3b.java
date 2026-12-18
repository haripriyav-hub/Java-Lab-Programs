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
    TwoWheeler(String no, int hours) {
        super(no, "TwoWheeler", hours);
    }

    public double calculateCharge() {
        if (parkingHours <= 2) return 20 * parkingHours;
        return 20 * 2 + 10 * (parkingHours - 2);
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle No: " + vehicleNumber + ", Type: " + vehicleType
                + ", Hours: " + parkingHours + ", Charge: Rs. " + calculateCharge());
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {
    FourWheeler(String no, int hours) {
        super(no, "FourWheeler", hours);
    }

    public double calculateCharge() {
        if (parkingHours <= 2) return 50 * parkingHours;
        return 50 * 2 + 30 * (parkingHours - 2);
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle No: " + vehicleNumber + ", Type: " + vehicleType
                + ", Hours: " + parkingHours + ", Charge: Rs. " + calculateCharge());
    }
}

public class Program3b {
    public static void main(String[] args) {
        ParkingCharge p;
        p = new TwoWheeler("KA01AB1234", 5);
        p.displayParkingDetails();
        p = new FourWheeler("KA05CD5678", 4);
        p.displayParkingDetails();
    }
}
