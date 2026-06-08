package model;

import java.util.Scanner;

public class Computer extends Asset {
    private int ram;
    private String cpu;

    public Computer() {
    }

    public Computer(String assetCode, String name, double purchasePrice, int ram, String cpu) {
        super(assetCode, name, purchasePrice);
        this.ram = ram;
        this.cpu = cpu;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public String getCpu() {
        return cpu;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    @Override
    public double getMarketValue() {
        return purchasePrice * 0.80;
    }

    @Override
    public void inputData(Scanner scanner, Asset[] arrAsset, int index) {
        super.inputData(scanner, arrAsset, index);
        while (true) {
            System.out.print("Nhap dung luong RAM (GB): ");
            try {
                this.ram = Integer.parseInt(scanner.nextLine());
                if (this.ram > 0) {
                    break;
                }
                System.out.println("RAM phai lon hon 0!");
            } catch (Exception e) {
                System.out.println("Vui long nhap so nguyen!");
            }
        }

        while (true) {
            System.out.print("Nhap loai CPU: ");
            this.cpu = scanner.nextLine().trim();
            if (!this.cpu.isEmpty()) {
                break;
            }
            System.out.println("CPU khong duoc de trong!");
        }
    }

    @Override
    public void displayData() {
        super.displayData();
        System.out.printf(" | Loai: May tinh | RAM: %dGB | CPU: %s | Gia hien tai (-20%%): %.2f\n",
                ram, cpu, getMarketValue());
    }
}