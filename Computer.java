/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.computersystemsimulator;

/**
 *
 * @author hp
 */

public class Computer {

    private String model;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean isPoweredOn;

    public Computer(String model, CPU cpu, RAM ram, Storage storage) {

        if (model == null || model.trim().isEmpty()
                || cpu == null || ram == null || storage == null) {
            throw new IllegalArgumentException("Invalid computer specifications!");
        }

        this.model = model;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.isPoweredOn = false;
    }

    public void powerOn() {
        isPoweredOn = true;
        System.out.println("Computer is now ON.");
    }

    public void shutDown() {
        isPoweredOn = false;
        System.out.println("Computer is now OFF.");
    }

    public void displayPowerStatus() {
        if (isPoweredOn) {
            System.out.println("Computer is ON.");
        } else {
            System.out.println("Computer is OFF.");
        }
    }

    public void displaySpecifications() {
        System.out.println("Computer Model: " + model);

        System.out.println("\nCPU Specifications:");
        cpu.displaySpecifications();

        System.out.println("\nRAM Specifications:");
        ram.displayMemoryInfo();

        System.out.println("\nStorage Specifications:");
        storage.displaySpecifications();
    }

    public String getModel() {
        return model;
    }

    public CPU getCpu() {
        return cpu;
    }

    public RAM getRam() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public boolean isPoweredOn() {
        return isPoweredOn;
    }
}

