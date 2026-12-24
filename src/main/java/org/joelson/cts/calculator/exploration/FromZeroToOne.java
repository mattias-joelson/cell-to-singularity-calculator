package org.joelson.cts.calculator.exploration;

import org.joelson.cts.calculator.model.Amount;
import org.joelson.cts.calculator.model.Garden;
import org.joelson.cts.calculator.model.GardenState;
import org.joelson.cts.calculator.model.Generator;
import org.joelson.cts.calculator.model.ImprovementCalculator;
import org.joelson.cts.calculator.model.builder.GardenBuilder;

import java.util.ArrayList;
import java.util.List;

public class FromZeroToOne {

    private static final String CURRENCY = "digits";

    private static Amount amount(double amount) {
        return new Amount(CURRENCY, amount);
    }

    private static void setGeneratorCount(Garden garden, GardenState state, String generatorName, int count) {
        Generator generator = garden.getGenerator(generatorName);
        state.setGeneratorCount(generator, count);
    }

    public static Garden createGarden(int costMultiplier, int productionMultiplier, float badgeBonus) {
        Garden garden = new Garden("From Zero to One");
        garden.addCurrency(CURRENCY);
        GardenBuilder builder = new GardenBuilder(garden, costMultiplier, productionMultiplier, badgeBonus);

        builder.createGenerator("Counting", amount(100), amount(1))

                .addEfficiencyUpgrade("Abacus", amount(1000), 1.1f)
                .addGeneratorRequirement("Counting")

                .addEfficiencyUpgrade("Numbered Rods", amount(5000), 1.1f)
                .addUpgradeRequirement("Abacus")

                .addEfficiencyUpgrade("Adding Machine", amount(10_000), 1.15f)
                .addUpgradeRequirement("Numbered Rods")

                .addEfficiencyUpgrade("Jacquard Loom", amount(30_000), 1.15f)
                .addUpgradeRequirement("Adding Machine")

                .addEfficiencyUpgrade("Analytic Engine", amount(60_000), 1.2f)
                .addUpgradeRequirement("Jacquard Loom")

                .addEfficiencyUpgrade("Census Machine", amount(100_000), 1.2f)
                .addUpgradeRequirement("Analytic Engine");

        builder.createGenerator("Computing", amount(250_000), amount(250))
                .addUpgradeRequirement("Census Machine")

                .addEfficiencyUpgrade("Differential Analyzer", amount(1.4e7), 2)
                .addGeneratorRequirement("Computing")

                .addEfficiencyUpgrade("Z1", amount(1.2e9), 200)
                .addUpgradeRequirement("Differential Analyzer")

                .addEfficiencyUpgrade("Mark 1", amount(7.9e11), 200)
                .addUpgradeRequirement("Z1")

                .addEfficiencyUpgrade("ENIAC", amount(2.6e13), 10)
                .addUpgradeRequirement("Mark 1")

                .addEfficiencyUpgrade("EDSAC", amount(4e16), 1000)
                .addUpgradeRequirement("ENIAC")

                .addEfficiencyUpgrade("UNIVAC", amount(1.9e18), 50)
                .addUpgradeRequirement("EDSAC")

                .addEfficiencyUpgrade("SAGE", amount(7.7e20), 200)
                .addGeneratorRequirement("Network")

                .addEfficiencyUpgrade("ATLAS", amount(3.3e24), 5000)
                .addUpgradeRequirement("SAGE")

                .addEfficiencyUpgrade("System/360", amount(2.5e26), 60)
                .addUpgradeRequirement("ATLAS");

        builder.createGenerator("Hardware", amount(1e6), amount(1000))
                .addGeneratorRequirement("Computing")

                .addEfficiencyUpgrade("Gears and Levers", amount(3.4e6), 1.1f) // Digits -> Gears and Levers
                .addGeneratorRequirement("Hardware")

                .addEfficiencyUpgrade("Relays", amount(5.6e9), 20) // Gears and Levers -> Relays
                .addUpgradeRequirement("Binary")

                .addEfficiencyUpgrade("Vacuum Tubes", amount(4.4e12), 1000) // Relays -> Vacuum Tubes
                .addUpgradeRequirement("Punch Card")

                .addEfficiencyUpgrade("Transistors", amount(5.4e23), 1e10f) // Vacuum Tubes -> Transistors
                .addUpgradeRequirement("Hard Disk")

                .addEfficiencyUpgrade("Integrated Circuit", amount(2.3e27), 5000) // Transistors -> Integrated Circuits
                .addUpgradeRequirement("System/360")

                .addEfficiencyUpgrade("Microprocessor", amount(2e29), 100) // Integrated Circuits -> Microprocessors
                .addUpgradeRequirement("Integrated Circuit")

                .addEfficiencyUpgrade("GPU", amount(9.8e45), 2e16f) // Microprocessors -> GPU
                .addUpgradeRequirement("Laptop");

        builder.createGenerator("Software", amount(6e7), amount(60_000))
                .addGeneratorRequirement("Computing")

                .addEfficiencyUpgrade("Binary", amount(2.5e8), 1.1f)
                .addGeneratorRequirement("Software")

                .addEfficiencyUpgrade("Assembly Code", amount(6.1e15), 1_000_000)
                .addUpgradeRequirement("Delay-Lines")

                .addEfficiencyUpgrade("High-Level Language", amount(6e21), 500_000)
                .addUpgradeRequirement("SAGE")

                .addEfficiencyUpgrade("Microcode", amount(2.9e25), 4000)
                .addUpgradeRequirement("ATLAS")

                .addEfficiencyUpgrade("Operating System", amount(2e34), 5e8f)
                .addUpgradeRequirement("Microcode")

                .addEfficiencyUpgrade("GUI", amount(2.8e38), 10_000)
                .addUpgradeRequirement("Operating System");

        builder.createGenerator("Storage", amount(3e10), amount(3e7))
                .addUpgradeRequirement("Relays")

                .addEfficiencyUpgrade("Punch Card", amount(1.5e11), 1.1f)
                .addGeneratorRequirement("Storage")

                .addEfficiencyUpgrade("Magnetic Tape", amount(2.7e17), 100_000)
                .addUpgradeRequirement("EDSAC")

                .addEfficiencyUpgrade("Hard Disk", amount(4.8e22), 100_000)
                .addUpgradeRequirement("SAGE")

                .addEfficiencyUpgrade("Floppy Disk", amount(1.9e33), 2e10f)
                .addUpgradeRequirement("Hobbyist Kit")

                .addEfficiencyUpgrade("Optical Storage", amount(4.3e41), 2e8f)
                .addUpgradeRequirement("GUI")

                .addEfficiencyUpgrade("Solid State Drives", amount(6.3e43), 100)
                .addUpgradeRequirement("Web Browser");

        builder.createGenerator("Memory", amount(1.5e14), amount(1.5e11))
                .addUpgradeRequirement("ENIAC")

                .addEfficiencyUpgrade("Delay-Lines", amount(9.5e14), 1.1f)
                .addGeneratorRequirement("Memory")

                .addEfficiencyUpgrade("Magnetic Core", amount(1.4e19), 200)
                .addUpgradeRequirement("EDSAC")

                .addEfficiencyUpgrade("Memory Chip", amount(1.8e32), 3e12f)
                .addUpgradeRequirement("Hobbyist Kit");

        builder.createGenerator("Network", amount(1e20), amount(1e17))
                .addUpgradeRequirement("Magnetic Core")

                .addEfficiencyUpgrade("Arpanet", amount(2.1e28), 2_000_000)
                .addUpgradeRequirement("System/360")

                .addEfficiencyUpgrade("Internet", amount(3.7e40), 5e11f)
                .addUpgradeRequirement("Home Computer")

                .addEfficiencyUpgrade("Web Browser", amount(5.2e42), 150)
                .addUpgradeRequirement("Internet")

                .addEfficiencyUpgrade("Social Web", amount(1.3e47), 20_000)
                .addUpgradeRequirement("Web Browser");

        builder.createGenerator("Personal Computer", amount(2e30), amount(2e27))
                .addUpgradeRequirement("System/360")

                .addEfficiencyUpgrade("Hobbyist Kit", amount(1.8e31), 1.25f)
                .addGeneratorRequirement("Personal Computer")

                .addEfficiencyUpgrade("IBM PC", amount(2.1e35), 2000)
                .addUpgradeRequirement("Hobbyist Kit")

                .addEfficiencyUpgrade("Home Computer", amount(2.2e36), 10)
                .addUpgradeRequirement("IBM PC")

                .addEfficiencyUpgrade("ZX Spectrum", amount(2.5e37), 10)
                .addUpgradeRequirement("Home Computer")

                .addEfficiencyUpgrade("Human-Centered Design", amount(3.1e39), 100)
                .addUpgradeRequirement("ZX Spectrum")

                .addEfficiencyUpgrade("Laptop", amount(7.8e44), 100_000)
                .addUpgradeRequirement("Human-Centered Design")

                .addEfficiencyUpgrade("Smartphone", amount(1.6e48), 1000)
                .addUpgradeRequirement("Laptop")

                .addEfficiencyUpgrade("Modern Computer", amount(2.2e49), 15)
                .addUpgradeRequirement("Smartphone")

                .addEfficiencyUpgrade("The Next Generation", amount(3e50), 20)
                .addUpgradeRequirement("Modern Computer");

        builder.with("Hardware").addEfficiencyEffect("ENIAC", 10);

        builder.with("Software").addEfficiencyEffect("Z1", 1.25f);

        builder.with("Memory").addEfficiencyEffect("EDSAC", 10);

        builder.with("Network").addEfficiencyEffect("SAGE", 1.25f);

        builder.resolveRequirements();

        return garden;
    }

    void main() {
        Garden garden = createGarden(1, 1, 0);
        GardenState state = new GardenState();
        state.updateGeneratorStates(garden);
//        state.setBoost(4);

//        Garden.generateGeneratorUpgradesNames(garden);

        setGeneratorCount(garden, state, "Counting", 1);

        String[] boughtUpgrades = {
//                "Abacus",
//                "Numbered Rods",
//                "Adding Machine",
//                "Jacquard Loom",
//                "Analytic Engine",
//                "Census Machine",

//                "Differential Analyzer",
//                "Z1",
//                "Mark 1",
//                "ENIAC",
//                "EDSAC",
//                "UNIVAC",
//                "SAGE",
//                "ATLAS",
//                "System/360",

//                "ENIAC",
//                "Gears and Levers",
//                "Relays",
//                "Vacuum Tubes",
//                "Transistors",
//                "Integrated Circuit",
//                "Microprocessor",
//                "GPU",

//                "Z1",
//                "Binary",
//                "Assembly Code",
//                "High-Level Language",
//                "Microcode",
//                "Operating System",
//                "GUI",

//                "Punch Card",
//                "Magnetic Tape",
//                "Hard Disk",
//                "Floppy Disk",
//                "Optical Storage",
//                "Solid State Drives",

//                "EDSAC",
//                "Delay-Lines",
//                "Magnetic Core",
//                "Memory Chip",

//                "SAGE",
//                "Arpanet",
//                "Internet",
//                "Web Browser",
//                "Social Web",

//                "Hobbyist Kit",
//                "IBM PC",
//                "Home Computer",
//                "ZX Spectrum",
//                "Human-Centered Design",
//                "Laptop",
//                "Smartphone",
//                "Modern Computer",
//                "The Next Generation",
        };

        for (String upgradeName : boughtUpgrades) {
            state.setUpgradeBought(garden.getUpgrade(upgradeName));
        }
        state.updateGeneratorStates(garden);

//        state.verifyAllUpgradesBought(garden);

        List<String> actions = new ArrayList<>();
        ImprovementCalculator.singleCurrencyApproach(garden, state, actions);
        actions.forEach(System.out::println);
    }
}
