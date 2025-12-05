public class Book {
    private String bookId;
    private String title;
    private String author;
    private String category;
    private int publicationYear;
    private boolean isAvailable;
    private int totalCopies;
    private int availableCopies;

    private static int totalBooks = 0;

    public Book() {
        totalBooks++;
        this.bookId = String.format("BK%03d", totalBooks);
    }

    public Book(String title, String author, String category, int publicationYear, int totalCopies) {
        this();
        setTitle(title);
        setAuthor(author);
        setCategory(category);
        setPublicationYear(publicationYear);
        setTotalCopies(totalCopies);
        this.availableCopies = totalCopies;
        this.isAvailable = totalCopies > 0;
    }

    // Methods

    public void displayBookInfo() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Judul: " + title);
        System.out.println("Penulis: " + author);
        System.out.println("Kategori: " + category);
        System.out.println("Tahun Terbit: " + publicationYear);
        System.out.println("Tersedia: " + availableCopies + "/" + totalCopies);
        System.out.println("Status: " + getAvailabilityStatus());
        System.out.println();
    }

    public boolean borrowBook() {
        if (availableCopies > 0) {
            availableCopies--;
            isAvailable = availableCopies > 0;
            return true;
        }
        return false;
    }

    public void returnBook() {
        if (availableCopies < totalCopies) {
            availableCopies++;
        }
        isAvailable = true;
    }

    public int getBookAge() {
        return 2025 - publicationYear;
    }

    public boolean isNewRelease() {
        return getBookAge() <= 2;
    }

    public String getAvailabilityStatus() {
        if (availableCopies == 0) return "Tidak Tersedia";
        if (availableCopies <= 5) return "Terbatas";
        return "Banyak Tersedia";
    }

    public static int getTotalBooks() { return totalBooks; }

    // Getters & Setters

    public String getBookId() { return bookId; }
    public String getTitle() { return title; }

    public void setTitle(String title) {
        if (title.isEmpty()) throw new IllegalArgumentException("Judul tidak boleh kosong!");
        this.title = title;
    }

    public String getAuthor() { return author; }

    public void setAuthor(String author) {
        if (author.isEmpty()) throw new IllegalArgumentException("Penulis tidak boleh kosong!");
        this.author = author;
    }

    public String getCategory() { return category; }

    public void setCategory(String category) {
        if (!category.equals("Fiction") && !category.equals("Non-Fiction") &&
                !category.equals("Science") && !category.equals("Technology") &&
                !category.equals("History"))
            throw new IllegalArgumentException("Kategori tidak valid!");
        this.category = category;
    }

    public int getPublicationYear() { return publicationYear; }

    public void setPublicationYear(int publicationYear) {
        if (publicationYear < 1900 || publicationYear > 2025)
            throw new IllegalArgumentException("Tahun terbit tidak valid!");
        this.publicationYear = publicationYear;
    }

    public int getTotalCopies() { return totalCopies; }

    public void setTotalCopies(int totalCopies) {
        if (totalCopies < 0) throw new IllegalArgumentException("Total salinan tidak valid!");
        this.totalCopies = totalCopies;
    }

    public int getAvailableCopies() { return availableCopies; }

    public void setAvailableCopies(int availableCopies) {
        if (availableCopies < 0 || availableCopies > totalCopies)
            throw new IllegalArgumentException("Salinan tersedia tidak valid!");
        this.availableCopies = availableCopies;
        isAvailable = availableCopies > 0;
    }
}
