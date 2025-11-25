public class DigitalMedia extends LibraryItem implements Borrowable {
    private double fileSize;
    private String format;

    public DigitalMedia(String title, int year, double fileSize, String format) {
        super(title, year);
        this.fileSize = fileSize;
        this.format = format;
    }

    @Override
    public void showInfo() {
        System.out.println("Digital Media: " + title + " (" + year + ")");
        System.out.println("File Size: " + fileSize + " MB");
        System.out.println("Format: " + format);
        System.out.println("Status: " + (isBorrowed ? "Dipinjam" : "Tersedia"));
    }

    @Override
    public void borrow() {
        if (!isBorrowed) {
            isBorrowed = true;
            System.out.println("Digital Media \"" + title + "\" berhasil dipinjam.");
        } else {
            System.out.println("Digital Media sedang dipinjam!");
        }
    }

    @Override
    public void returnItem() {
        if (isBorrowed) {
            isBorrowed = false;
            System.out.println("Digital Media \"" + title + "\" berhasil dikembalikan.");
        } else {
            System.out.println("Digital Media belum dipinjam!");
        }
    }
}
