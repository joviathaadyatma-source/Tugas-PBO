import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        LibraryItem[] items = {
            new Book("Clean Code", 2008, "Robert C. Martin"),
            new Magazine("National Geographic", 2023, "Edisi 112"),
            new DigitalMedia("Data Science Series", 2021, 150.5, "PDF")
        };

        System.out.println("=== Sistem Perpustakaan ===\n");
        System.out.println("Daftar Item:\n");

        for (int i = 0; i < items.length; i++) {
            System.out.print((i + 1) + ". ");
            items[i].showInfo();
            System.out.println();
        }

        System.out.print("Pilih item (1/2/3): ");
        int pilihItem = input.nextInt() - 1;

        if (pilihItem < 0 || pilihItem >= items.length) {
            System.out.println("Pilihan tidak valid!");
            return;
        }

        Borrowable selectedItem = (Borrowable) items[pilihItem];

        System.out.println("\nAksi:");
        System.out.println("1. Pinjam");
        System.out.println("2. Kembalikan");
        System.out.print("Masukkan pilihan: ");
        int aksi = input.nextInt();

        System.out.println();

        if (aksi == 1) {
            selectedItem.borrow();
        } else if (aksi == 2) {
            selectedItem.returnItem();
        } else {
            System.out.println("Aksi tidak valid!");
        }
    }
}
