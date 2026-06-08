package model;

import java.util.Scanner;

public abstract class Asset {
    protected String assetCode;
    protected String name;
    protected double purchasePrice;

    public Asset() {
    }

    public Asset(String assetCode, String name, double purchasePrice) {
        this.assetCode = assetCode;
        this.name = name;
        this.purchasePrice = purchasePrice;
    }

    public String getAssetCode() {
        return assetCode;
    }

    public void setAssetCode(String assetCode) {
        this.assetCode = assetCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public abstract double getMarketValue();

    public void inputData(Scanner scanner, Asset[] arrAsset, int index) {
        while (true) {
            System.out.print("Nhap ma tai san: ");
            String id = scanner.nextLine().trim();
            if (id.isEmpty()) {
                System.out.println("Ma tai san khong duoc de trong!");
                continue;
            }
            boolean isExist = false;
            for (int i = 0; i < index; i++) {
                if (arrAsset[i].getAssetCode().equalsIgnoreCase(id)) {
                    isExist = true;
                    break;
                }
            }
            if (!isExist) {
                this.assetCode = id;
                break;
            } else {
                System.out.println("Ma tai san nay da ton tai!");
            }
        }

        while (true) {
            System.out.print("Nhap ten tai san: ");
            this.name = scanner.nextLine().trim();
            if (!this.name.isEmpty()) {
                break;
            }
            System.out.println("Ten tai san khong duoc de trong!");
        }

        while (true) {
            System.out.print("Nhap gia mua goc: ");
            try {
                this.purchasePrice = Double.parseDouble(scanner.nextLine());
                if (this.purchasePrice > 0) {
                    break;
                }
                System.out.println("Gia mua phai lon hon 0!");
            } catch (Exception e) {
                System.out.println("Vui long nhap so thuc hop le!");
            }
        }
    }

    public void displayData() {
        System.out.printf("Ma: %s | Ten: %-15s | Gia goc: %.2f", assetCode, name, purchasePrice);
    }
}