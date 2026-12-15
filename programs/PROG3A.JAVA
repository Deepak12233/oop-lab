import java.util.Scanner;

abstract class EnergySource {
    String sourceId;
    String sourceName;
    double energyGenerated;

    EnergySource(String sourceId, String sourceName, double energyGenerated) {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }

    abstract double calculateEfficiency();

    void displayDetails() {
        System.out.println("Source ID: " + sourceId + " | Source Name: " + sourceName + " | Energy Generated: " + energyGenerated + " kWh");
        System.out.printf("Efficiency: %.2f%%\n", calculateEfficiency());
    }
}

class SolarEnergy extends EnergySource {
    SolarEnergy(String sourceId, String sourceName, double energyGenerated) {
        super(sourceId, sourceName, energyGenerated);
    }

    @Override
    double calculateEfficiency() {
        return (energyGenerated / 5000.0) * 100.0;
    }
}

class WindEnergy extends EnergySource {
    WindEnergy(String sourceId, String sourceName, double energyGenerated) {
        super(sourceId, sourceName, energyGenerated);
    }

    @Override
    double calculateEfficiency() {
        return (energyGenerated / 8000.0) * 100.0;
    }
}

public class EnergyDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Solar Energy Details:");
        System.out.print("Source ID: ");
        String sId = sc.nextLine();
        System.out.print("Source Name: ");
        String sName = sc.nextLine();
        System.out.print("Energy Generated (kWh): ");
        double sEnergy = sc.nextDouble();
        sc.nextLine();

        System.out.println("\nEnter Wind Energy Details:");
        System.out.print("Source ID: ");
        String wId = sc.nextLine();
        System.out.print("Source Name: ");
        String wName = sc.nextLine();
        System.out.print("Energy Generated (kWh): ");
        double wEnergy = sc.nextDouble();

        EnergySource source;

        System.out.println("\n--- Solar Energy Report ---");
        source = new SolarEnergy(sId, sName, sEnergy);
        source.displayDetails();

        System.out.println("\n--- Wind Energy Report ---");
        source = new WindEnergy(wId, wName, wEnergy);
        source.displayDetails();

        sc.close();
    }
}
