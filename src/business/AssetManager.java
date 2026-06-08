package business;

import model.Asset;

public class AssetManager {
    private Asset[] assets;
    private int count;

    public AssetManager() {
        this.assets = new Asset[100];
        this.count = 0;
    }

    public Asset[] getAssets() {
        return assets;
    }

    public int getCount() {
        return count;
    }

    public void addAsset(Asset asset) {
        if (count < assets.length) {
            assets[count++] = asset;
        } else {
            System.out.println("Bo nho da day, khong the them tai san!");
        }
    }

    public int findAssetIndexByCode(String assetCode) {
        for (int i = 0; i < count; i++) {
            if (assets[i].getAssetCode().equalsIgnoreCase(assetCode)) {
                return i;
            }
        }
        return -1;
    }

    public void searchAssets(String assetCode) {
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (assets[i].getAssetCode().equalsIgnoreCase(assetCode)) {
                assets[i].displayData();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong tim thay tai san nao co ma: " + assetCode);
        }
    }

    public void searchAssets(double minPurchasePrice) {
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (assets[i].getPurchasePrice() > minPurchasePrice) {
                assets[i].displayData();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong tim thay tai san nao co gia mua lon hon: " + minPurchasePrice);
        }
    }
}