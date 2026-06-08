package presentation;

import business.AssetManager;
import java.util.Scanner;
import model.Asset;
import model.Computer;
import model.NetworkDevice;

public class TechAssetManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AssetManager manager = new AssetManager();

        while (true) {
            System.out.println("================ HE THONG TECHASSET ================");
            System.out.println("1. Nhap tai san moi");
            System.out.println("2. Xuat bao cao tai san (Gia sau khau hao)");
            System.out.println("3. Tim kiem tai san");
            System.out.println("4. Sua gia mua tai san");
            System.out.println("5. Thoat");
            System.out.println("====================================================");
            System.out.print("Lua chon cua ban: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Dinh dang khong hop le! Vui long nhap so nguyen.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("Chon loai tai san (1. May tinh | 2. Thiet bi mang): ");
                    int type = -1;
                    try {
                        type = Integer.parseInt(scanner.nextLine());
                    } catch (Exception e) {
                        System.out.println("Lua chon phai la so!");
                        break;
                    }

                    if (type == 1) {
                        Computer comp = new Computer();
                        comp.inputData(scanner, manager.getAssets(), manager.getCount());
                        manager.addAsset(comp);
                        System.out.println("Them may tinh thanh cong!");
                    } else if (type == 2) {
                        NetworkDevice net = new NetworkDevice();
                        net.inputData(scanner, manager.getAssets(), manager.getCount());
                        manager.addAsset(net);
                        System.out.println("Them thiet bi mang thanh cong!");
                    } else {
                        System.out.println("Lua chon khong phu hop!");
                    }
                    break;

                case 2:
                    if (manager.getCount() == 0) {
                        System.out.println("Danh sach tai san hien dang trong!");
                    } else {
                        System.out.println("--- BAO CAO GIA TRI TAI SAN ---");
                        for (int i = 0; i < manager.getCount(); i++) {
                            showValue(manager.getAssets()[i]);
                        }
                    }
                    break;

                case 3:
                    System.out.println("Chon cach tim kiem (1. Theo ma tai san | 2. Theo gia mua toi thieu): ");
                    int searchType = -1;
                    try {
                        searchType = Integer.parseInt(scanner.nextLine());
                    } catch (Exception e) {
                        System.out.println("Vui long nhap so!");
                        break;
                    }

                    if (searchType == 1) {
                        System.out.print("Nhap ma tai san can tim: ");
                        String code = scanner.nextLine().trim();
                        manager.searchAssets(code);
                    } else if (searchType == 2) {
                        System.out.print("Nhap gia mua de lam tieu chi loc (>): ");
                        try {
                            double price = Double.parseDouble(scanner.nextLine());
                            manager.searchAssets(price);
                        } catch (Exception e) {
                            System.out.println("Gia tri nhap vao phai la so thuc!");
                        }
                    } else {
                        System.out.println("Khong co lua chon nay!");
                    }
                    break;

                case 4:
                    System.out.print("Nhap ma tai san can sua lai gia mua: ");
                    String editCode = scanner.nextLine().trim();
                    int foundIdx = manager.findAssetIndexByCode(editCode);

                    if (foundIdx != -1) {
                        Asset asset = manager.getAssets()[foundIdx];
                        while (true) {
                            System.out.print("Nhap gia mua goc moi: ");
                            try {
                                double newPrice = Double.parseDouble(scanner.nextLine());
                                if (newPrice > 0) {
                                    asset.setPurchasePrice(newPrice);
                                    System.out.println("Cap nhat gia mua goc thanh cong!");
                                    break;
                                }
                                System.out.println("Gia mua phai lon hon 0!");
                            } catch (Exception e) {
                                System.out.println("Vui long nhap so thuc hop le!");
                            }
                        }
                    } else {
                        System.out.println("Khong tim thay ma tai san nay tren he thong!");
                    }
                    break;

                case 5:
                    System.out.println("Chuong trinh ket thuc. Tam biet!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Vui long chon tu 1 den 5!");
                    break;
            }
        }
    }

    public static void showValue(Asset a) {
        a.displayData();
    }
}