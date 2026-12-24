package org.joelson.cts.calculator.controller;

import org.joelson.cts.calculator.exploration.FromZeroToOne;
import org.joelson.cts.calculator.model.Garden;
import org.joelson.cts.calculator.model.GardenState;
import org.joelson.cts.calculator.model.Generator;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FromZeroToOneController {

    private static final String GARDEN_CHALLENGE_LEVEL = "/fromzerotoone-challenge-level";
    private static final String GARDEN_BOOST = "/fromzerotoone-boost";
    private static final String GARDEN_PRODUCTION_INCREASE = "/fromzerotoone-production-increase";
    private static final String GARDEN_GET = "/fromzerotoone";
    private static final String GARDEN_GENERATOR_UPDATE = "/fromzerotoone-generator-update";
    private static final String GARDEN_GENERATOR_INCREMENT = "/fromzerotoone-generator-increment";
    private static final String GARDEN_GENERATOR_DECREMENT = "/fromzerotoone-generator-decrement";
    private static final String GARDEN_UPGRADE = "/fromzerotoone-upgrade";

    private final ExplorationUpdater updater;

    public FromZeroToOneController() {
        updater = new ExplorationUpdater(FromZeroToOne::createGarden, GARDEN_CHALLENGE_LEVEL, GARDEN_BOOST,
                GARDEN_PRODUCTION_INCREASE, GARDEN_GET, GARDEN_GENERATOR_UPDATE, GARDEN_GENERATOR_INCREMENT,
                GARDEN_GENERATOR_DECREMENT, GARDEN_UPGRADE);
        initState();
    }

    private void initState() {
        Garden garden = updater.getGarden();
        GardenState state = updater.getState();
        state.clearUpgradesBought();
//        state.setBoost(4);
        state.updateGeneratorStates(garden);

        setGeneratorCount("Personal Computer", 0);
        setGeneratorCount("Network", 0);
        setGeneratorCount("Memory", 0);
        setGeneratorCount("Storage", 0);
        setGeneratorCount("Software", 0);
        setGeneratorCount("Hardware", 0);
        setGeneratorCount("Computing", 0);
        setGeneratorCount("Counting", 1);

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

//                "Gears and Levers",
//                "Relays",
//                "Vacuum Tubes",
//                "Transistors",
//                "Integrated Circuit",
//                "Microprocessor",
//                "GPU",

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

//                "Delay-Lines",
//                "Magnetic Core",
//                "Memory Chip",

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
    }

    private void setGeneratorCount(String generatorName, int count) {
        Generator generator = updater.getGarden().getGenerator(generatorName);
        updater.getState().setGeneratorCount(generator, count);
    }

    @PostMapping(GARDEN_CHALLENGE_LEVEL)
    public String fromZeroToOneChallengeLevel(Model model, String value) {
        return updater.updateChallengeLevel(model, value);
    }

    @PostMapping(GARDEN_BOOST)
    public String fromZeroToOneBoost(Model model, String value) {
        return updater.updateBoost(model, value);
    }

    @PostMapping(GARDEN_PRODUCTION_INCREASE)
    public String fromZeroToOneProductionIncrease(Model model, String value) {
        return updater.updateProductionIncrease(model, value);
    }

    @GetMapping(GARDEN_GET)
    public String fromZeroToOne(Model model) {
        initState();
        return updater.garden(model);
    }

    @PostMapping(GARDEN_GENERATOR_UPDATE)
    public String fromZeroToOneGeneratorUpdate(Model model, String target, String value) {
        return updater.gardenGeneratorUpdate(model, target, value);
    }

    @PostMapping(GARDEN_GENERATOR_INCREMENT)
    public String fromZeroToOneGeneratorIncrement(Model model, String target) {
        return updater.gardenGeneratorIncrement(model, target);
    }

    @PostMapping(GARDEN_GENERATOR_DECREMENT)
    public String fromZeroToOneGeneratorDecrement(Model model, String target) {
        return updater.gardenGeneratorDecrement(model, target);
    }

    @PostMapping(GARDEN_UPGRADE)
    public String fromZeroToOneUpgrade(Model model, String target, String value) {
        return updater.gardenUpgrade(model, target, value);
    }
}
