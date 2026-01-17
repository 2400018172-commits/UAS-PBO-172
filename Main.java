import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Item> BarangToko = new ArrayList<>();
    private static List<Item> BarangPemain = new ArrayList<>();
    private static double UangPemain = 100;
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        TOKO_ALYONG();
        boolean Jalan = true;

        System.out.println("SELAMAT DATANG DI TOKO ALYONG IN GAME");
        System.out.println("Koin Anda Ada Sebanyak "+UangPemain);

        while (Jalan) {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Beli item");
            System.out.println("2. Jual item");
            System.out.println("3. Lihat inventaris toko");
            System.out.println("4. Lihat uang dan inventaris Anda");
            System.out.println("5. Keluar");
            System.out.print("Pilih: ");
            int Pilihan = input.nextInt();

            switch (Pilihan) {
                case 1:
                    MenuBeli();
                    break;
                case 2:
                    MenuJual();
                    break;
                case 3:
                    DaftarBarangToko();
                    break;
                case 4:
                    DaftarBarangPemain();
                    break;
                case 5:
                    Jalan = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
        System.out.println("Terima kasih telah bermain!");
    }

    public static void TOKO_ALYONG() {
        BarangToko.add(new Peralatan("pedang besi", 10));
        BarangToko.add(new Peralatan("pedang kayu", 2));
        BarangToko.add(new Peralatan("pedang diamond", 100));
        BarangToko.add(new Peralatan("busur kayu", 10));
        BarangToko.add(new Peralatan("busur modern", 25));

        BarangToko.add(new Ramuan("healing potion", 5));
        BarangToko.add(new Ramuan("speed potion", 8));

        BarangToko.add(new Tameng("tameng kayu", 15));
        BarangToko.add(new Tameng("tameng besi", 25));
        BarangToko.add(new Tameng("tameng emas", 50));

        BarangToko.add(new Material("besi", 3));
        BarangToko.add(new Material("emas", 20));
        BarangToko.add(new Material("berlian", 50));
    }

    public static void DaftarBarangPemain() {
        System.out.println("\n--- Status Anda ---");
        System.out.println("Uang: " + (int) UangPemain + " koin");
        System.out.println("--- Inventaris Anda ---");
        if (BarangPemain.isEmpty()) {
            System.out.println("Kosong.");
        } else {
            for (Item item : BarangPemain) {
                item.displayInfo();
            }
        }
    }

    public static void MenuBeli() {
        System.out.println("\n=== Menu beli ===");
        System.out.println("1. Peralatan");
        System.out.println("2. Material");
        System.out.print("Pilih: ");
        int Pilihan = input.nextInt();

        if (Pilihan == 1) {
            MenuBeliPralatan();
        } else if (Pilihan == 2) {
            MenuBeliMaterial();
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    public static void MenuBeliPralatan() {
        System.out.println("\n=== Daftar Peralatan ===");
        System.out.println("1. Senjata");
        System.out.println("2. Ramuan");
        System.out.println("3. Tameng");
        System.out.print("Pilih: ");
        int Pilihan = input.nextInt();

        if (Pilihan == 1) {
            BeliPeralatan();
        } else if (Pilihan == 2) {
            BeliRamuan();
        } else if (Pilihan == 3) {
            BeliTameng();
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    public static void MenuBeliMaterial() {
        System.out.println("\n=== Daftar Material ===");
        List<Material> materials = new ArrayList<>();
        for (Item item : BarangToko) {
            if (item instanceof Material) {
                materials.add((Material) item);
            }
        }

        int index = 1;
        for (Material material : materials) {
            System.out.print(index + ". ");
            material.displayInfo();
            index++;
        }

        System.out.print("Pilih: ");
        int Pilihan = input.nextInt();

        if (Pilihan > 0 && Pilihan <= materials.size()) {
            Material selected = materials.get(Pilihan - 1);
            if (UangPemain >= selected.getPrice()) {
                UangPemain -= selected.getPrice();
                BarangToko.remove(selected);
                BarangPemain.add(selected);
                System.out.println("Anda membeli: " + selected.getName());
            } else {
                System.out.println("Uang tidak cukup untuk membeli " + selected.getName());
            }
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    public static void BeliPeralatan() {
        System.out.println("\n=== Daftar Senjata ===");
        List<Peralatan> weapons = new ArrayList<>();
        for (Item item : BarangToko) {
            if (item instanceof Peralatan) {
                weapons.add((Peralatan) item);
            }
        }

        int index = 1;
        for (Peralatan weapon : weapons) {
            System.out.print(index + ". ");
            weapon.displayInfo();
            index++;
        }

        System.out.print("Pilih: ");
        int Pilihan = input.nextInt();

        if (Pilihan > 0 && Pilihan <= weapons.size()) {
            Peralatan selected = weapons.get(Pilihan - 1);
            if (UangPemain >= selected.getPrice()) {
                UangPemain -= selected.getPrice();
                BarangToko.remove(selected);
                BarangPemain.add(selected);
                System.out.println("Anda membeli: " + selected.getName());
            } else {
                System.out.println("Uang tidak cukup untuk membeli " + selected.getName());
            }
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    public static void BeliRamuan() {
        System.out.println("\n=== Daftar Ramuan ===");
        List<Ramuan> potions = new ArrayList<>();
        for (Item item : BarangToko) {
            if (item instanceof Ramuan) {
                potions.add((Ramuan) item);
            }
        }

        int index = 1;
        for (Ramuan potion : potions) {
            System.out.print(index + ". ");
            potion.displayInfo();
            index++;
        }

        System.out.print("Pilih: ");
        int Pilihan = input.nextInt();

        if (Pilihan > 0 && Pilihan <= potions.size()) {
            Ramuan selected = potions.get(Pilihan - 1);
            if (UangPemain >= selected.getPrice()) {
                UangPemain -= selected.getPrice();
                BarangToko.remove(selected);
                BarangPemain.add(selected);
                System.out.println("Anda membeli: " + selected.getName());
            } else {
                System.out.println("Uang tidak cukup untuk membeli " + selected.getName());
            }
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    public static void BeliTameng() {
        System.out.println("\n=== Daftar Tameng ===");
        List<Tameng> shields = new ArrayList<>();
        for (Item item : BarangToko) {
            if (item instanceof Tameng) {
                shields.add((Tameng) item);
            }
        }

        int index = 1;
        for (Tameng shield : shields) {
            System.out.print(index + ". ");
            shield.displayInfo();
            index++;
        }

        System.out.print("Pilih: ");
        int Pilihan = input.nextInt();

        if (Pilihan > 0 && Pilihan <= shields.size()) {
            Tameng selected = shields.get(Pilihan - 1);
            if (UangPemain >= selected.getPrice()) {
                UangPemain -= selected.getPrice();
                BarangToko.remove(selected);
                BarangPemain.add(selected);
                System.out.println("Anda membeli: " + selected.getName());
            } else {
                System.out.println("Uang tidak cukup untuk membeli " + selected.getName());
            }
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    public static void MenuJual() {
        System.out.println("\n=== MENU JUAL ===");
        System.out.println("1. Peralatan");
        System.out.println("2. Material");
        System.out.print("Pilih: ");
        int Pilihan = input.nextInt();

        if (Pilihan == 1) {
            JualPeralatan();
        } else if (Pilihan == 2) {
            JualMaterial();
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    public static void JualPeralatan() {
        System.out.println("\n=== Daftar Peralatan yang Dijual ===");
        System.out.println("1. Senjata");
        System.out.println("2. Ramuan");
        System.out.println("3. Tameng");
        System.out.print("Pilih: ");
        int Pilihan = input.nextInt();

        if (Pilihan == 1) {
            sellPeralatanList();
        } else if (Pilihan == 2) {
            sellRamuanList();
        } else if (Pilihan == 3) {
            sellTamengList();
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    public static void JualMaterial() {
        System.out.println("\n=== Daftar Material ===");
        List<Material> materials = new ArrayList<>();
        for (Item item : BarangPemain) {
            if (item instanceof Material) {
                materials.add((Material) item);
            }
        }

        int index = 1;
        for (Material material : materials) {
            System.out.print(index + ". ");
            System.out.println(material.getName() + " Harga " + (int) (material.getPrice() * 0.6) + " koin"); // Harga jual 60%
            index++;
        }

        System.out.print("Pilih: ");
        int Pilihan = input.nextInt();

        if (Pilihan > 0 && Pilihan <= materials.size()) {
            Material selected = materials.get(Pilihan - 1);
            double HargaJual = selected.getPrice() * 0.6;
            UangPemain += HargaJual;
            BarangPemain.remove(selected);
            BarangToko.add(selected); // Kembali ke toko
            System.out.println("Anda menjual: " + selected.getName() + " seharga " + (int) HargaJual + " koin");
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    public static void sellPeralatanList() {
        System.out.println("\n=== Daftar Senjata ===");
        List<Peralatan> weapons = new ArrayList<>();
        for (Item item : BarangPemain) {
            if (item instanceof Peralatan) {
                weapons.add((Peralatan) item);
            }
        }

        int index = 1;
        for (Peralatan weapon : weapons) {
            System.out.print(index + ". ");
            System.out.println(weapon.getName() + " Harga " + (int) (weapon.getPrice() * 0.7) + " koin");
            index++;
        }

        System.out.print("Pilih: ");
        int Pilihan = input.nextInt();

        if (Pilihan > 0 && Pilihan <= weapons.size()) {
            Peralatan selected = weapons.get(Pilihan - 1);
            double HargaJual = selected.getPrice() * 0.7;
            UangPemain += HargaJual;
            BarangPemain.remove(selected);
            BarangToko.add(selected); // Kembali ke toko
            System.out.println("Anda menjual: " + selected.getName() + " seharga " + (int) HargaJual + " koin");
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    public static void sellRamuanList() {
        System.out.println("\n=== Daftar Ramuan ===");
        List<Ramuan> potions = new ArrayList<>();
        for (Item item : BarangPemain) {
            if (item instanceof Ramuan) {
                potions.add((Ramuan) item);
            }
        }

        int index = 1;
        for (Ramuan potion : potions) {
            System.out.print(index + ". ");
            System.out.println(potion.getName() + " Harga " + (int) (potion.getPrice() * 0.5) + " koin");
            index++;
        }

        System.out.print("Pilih: ");
        int Pilihan = input.nextInt();

        if (Pilihan > 0 && Pilihan <= potions.size()) {
            Ramuan selected = potions.get(Pilihan - 1);
            double HargaJual = selected.getPrice() * 0.5;
            UangPemain += HargaJual;
            BarangPemain.remove(selected);
            BarangToko.add(selected);
            System.out.println("Anda menjual: " + selected.getName() + " seharga " + (int) HargaJual + " koin");
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    public static void sellTamengList() {
        System.out.println("\n=== Daftar Tameng ===");
        List<Tameng> shields = new ArrayList<>();
        for (Item item : BarangPemain) {
            if (item instanceof Tameng) {
                shields.add((Tameng) item);
            }
        }

        int index = 1;
        for (Tameng shield : shields) {
            System.out.print(index + ". ");
            System.out.println(shield.getName() + " Harga " + (int) (shield.getPrice() * 0.7) + " koin");
            index++;
        }

        System.out.print("Pilih: ");
        int Pilihan = input.nextInt();

        if (Pilihan > 0 && Pilihan <= shields.size()) {
            Tameng selected = shields.get(Pilihan - 1);
            double HargaJual = selected.getPrice() * 0.7;
            UangPemain += HargaJual;
            BarangPemain.remove(selected);
            BarangToko.add(selected);
            System.out.println("Anda menjual: " + selected.getName() + " seharga " + (int) HargaJual + " koin");
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    public static void DaftarBarangToko() {
        System.out.println("\n--- Inventaris Toko ---");
        if (BarangToko.isEmpty()) {
            System.out.println("Toko kosong.");
        } else {
            for (Item item : BarangToko) {
                item.displayInfo();
            }
        }
    }
}