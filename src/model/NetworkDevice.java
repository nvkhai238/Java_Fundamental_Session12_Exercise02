package model;

import java.util.Scanner;

public class NetworkDevice extends Asset {
    private int numberOfPorts;

    public NetworkDevice() {
    }

    public NetworkDevice(String assetCode, String name, double purchasePrice, int numberOfPorts) {
        super(assetCode, name, purchasePrice);
        this.numberOfPorts = numberOfPorts;
    }

    public int getNumberOfPorts() {
        return numberOfPorts;
    }

    public void setNumberOfPorts(int numberOfPorts) {
        this.numberOfPorts = numberOfPorts;
    }

    @Override
    public double getMarketValue() {
        return purchasePrice * 0.90;
    }

    @Override
    public void inputData(Scanner scanner, Asset[] arrAsset, int index) {
        super.inputData(scanner, arrAsset, index);
        while (true) {
            System.out.print("Nhap so luong cong (Ports): ");
            try {
                this.numberOfPorts = Integer.parseInt(scanner.nextLine());
                if (this.numberOfPorts > 0) {
                    break;
                }
                System.out.println("So luong cong phai lon hon 0!");
            } catch (Exception e) {
                System.out.println("Vui long nhap so nguyen!");
            }
        }
    }

    @Override
    public void displayData() {
        super.displayData();
        System.out.printf(" | Loai: Thiet bi mang | So Ports: %d | Gia hien tai (-10%%): %.2f\n",
                numberOfPorts, getMarketValue());
    }
}