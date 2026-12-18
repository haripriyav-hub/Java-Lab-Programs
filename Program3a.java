abstract class EnergySource {
    int sourceId;
    String sourceName;
    double energyGenerated; // kWh

    EnergySource(int sourceId, String sourceName, double energyGenerated) {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }

    abstract double calculateEfficiency();

    void display() {
        System.out.println("ID: " + sourceId + ", Name: " + sourceName + ", Energy: " + energyGenerated + " kWh");
        System.out.printf("Efficiency: %.2f%%%n", calculateEfficiency());
    }
}

class SolarEnergy extends EnergySource {
    SolarEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    double calculateEfficiency() {
        return (energyGenerated / 5000) * 100;
    }
}

class WindEnergy extends EnergySource {
    WindEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    double calculateEfficiency() {
        return (energyGenerated / 8000) * 100;
    }
}

public class Program3a {
    public static void main(String[] args) {
        EnergySource e;
        e = new SolarEnergy(1, "Solar Farm", 4000);
        e.display();
        System.out.println();
        e = new WindEnergy(2, "Wind Farm", 6000);
        e.display();
    }
}
