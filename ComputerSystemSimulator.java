/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.computersystemsimulator;

/**
 *
 * @author hp
 */


import java.util.Scanner;

public class ComputerSystemSimulator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create hardware components
        CPU cpu = new CPU("Intel Core i7", 8, 3.5, 0, 0);
        RAM ram = new RAM(16);

        // Choose storage type
        System.out.println("Choose Storage Type:");
        System.out.println("1. SSD");
        System.out.println("2. HDD");
        System.out.println("3. Flash Drive");
        System.out.println("4. CD");
        System.out.println("5. DVD");

        System.out.print("Enter your choice: ");
        int storageChoice = input.nextInt();

        Storage storage;

        switch (storageChoice) {
            case 1:
                storage = new SSD("Samsung SSD", 512);
                break;
            case 2:
                storage = new HDD("Seagate HDD", 1000);
                break;
            case 3:
                storage = new FlashDrive("USB Flash Drive", 64);
                break;
            case 4:
                storage = new CD("CD", 0.7);
                break;
            case 5:
                storage = new DVD("DVD", 4.7);
                break;
            default:
                System.out.println("Invalid choice! SSD will be selected.");
                storage = new SSD("Samsung SSD", 512);
        }

        // Create Computer
        Computer computer = new Computer("My Computer", cpu, ram, storage);

        int choice;

        do {
            System.out.println("\n===== COMPUTER SYSTEM SIMULATOR =====");
            System.out.println("1. Display Computer Specifications");
            System.out.println("2. Power On Computer");
            System.out.println("3. Shut Down Computer");
            System.out.println("4. Display Power Status");
            System.out.println("5. Display RAM Information");
            System.out.println("6. Allocate RAM");
            System.out.println("7. Release RAM");
            System.out.println("8. Display Storage Information");
            System.out.println("9. Store Data");
            System.out.println("10. Remove Data");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    computer.displaySpecifications();
                    break;

                case 2:
                    computer.powerOn();
                    break;

                case 3:
                    computer.shutDown();
                    break;

                case 4:
                    computer.displayPowerStatus();
                    break;

                case 5:
                    ram.displayMemoryInfo();
                    break;

                case 6:
                    System.out.print("Enter RAM amount to allocate: ");
                    double allocateAmount = input.nextDouble();

                    if (ram.allocateMemory(allocateAmount)) {
                        System.out.println("Memory allocated successfully.");
                    } else {
                        System.out.println("Invalid amount or not enough available memory!");
                    }
                    break;

                case 7:
                    System.out.print("Enter RAM amount to release: ");
                    double releaseAmount = input.nextDouble();

                    if (ram.releaseMemory(releaseAmount)) {
                        System.out.println("Memory released successfully.");
                    } else {
                        System.out.println("Invalid amount or not enough used memory!");
                    }
                    break;

                case 8:
                    storage.displaySpecifications();
                    break;

                case 9:
                    System.out.print("Enter storage amount to store: ");
                    double storeAmount = input.nextDouble();

                    if (storage.store(storeAmount)) {
                        System.out.println("Data stored successfully.");
                    } else {
                        System.out.println("Invalid operation! Cannot store data.");
                    }
                    break;

                case 10:
                    System.out.print("Enter storage amount to remove: ");
                    double removeAmount = input.nextDouble();

                    if (storage.remove(removeAmount)) {
                        System.out.println("Data removed successfully.");
                    } else {
                        System.out.println("Invalid operation! Cannot remove data.");
                    }
                    break;

                case 0:
                    System.out.println("Exiting Computer System Simulator...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 0);

        input.close();
    }
}

