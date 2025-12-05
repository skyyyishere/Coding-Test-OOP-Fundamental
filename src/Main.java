public class Main {
    public static void main(String[] args) {

        System.out.println("============================================");
        System.out.println("LIBRARY MANAGEMENT SYSTEM");
        System.out.println("============================================\n");

        // Membuat Member
        System.out.println("=== REGISTRASI ANGGOTA ===");

        Member m1 = new Member("Andi", "andi@mail.com", "081234567890", 2018, "Silver");
        System.out.println("✓ Anggota berhasil ditambahkan: " + m1.getMemberId() + " - " + m1.getName() + " (" + m1.setMembershipType() + ")");

        Member m2 = new Member("Budi", "budi@mail.com", "081234567891", 2020, "Gold");
        System.out.println("✓ Anggota berhasil ditambahkan: " + m2.getMemberId() + " - " + m2.getName() + " (" + m2.setMembershipType() + ")");

        Member m3 = new Member("Cici", "cici@mail.com", "081234567892", 2022, "Platinum");
        System.out.println("✓ Anggota berhasil ditambahkan: " + m3.getMemberId() + " - " + m3.getName() + " (" + m3.setMembershipType() + ")");

        Member m4 = new Member("Dodi", "dodi@mail.com", "081234567893", 2024, "Silver");
        System.out.println("✓ Anggota berhasil ditambahkan: " + m4.getMemberId() + " - " + m4.getName() + " (" + m4.setMembershipType() + ")\n");

        // Membuat Buku
        System.out.println("=== REGISTRASI BUKU ===");

        Book b1 = new Book("Java Basics", "John Doe", "Technology", 2020, 10);
        System.out.println("✓ Buku berhasil ditambahkan: " + b1.getBookId() + " - \"" + b1.getTitle() + "\" by " + b1.getAuthor());

        Book b2 = new Book("Science Today", "Albert", "Science", 2022, 3);
        System.out.println("✓ Buku berhasil ditambahkan: " + b2.getBookId() + " - \"" + b2.getTitle() + "\" by " + b2.getAuthor());

        Book b3 = new Book("History of Asia", "Clark", "History", 2001, 2);
        System.out.println("✓ Buku berhasil ditambahkan: " + b3.getBookId() + " - \"" + b3.getTitle() + "\" by " + b3.getAuthor());

        Book b4 = new Book("Fiction Star", "Lia", "Fiction", 2024, 7);
        System.out.println("✓ Buku berhasil ditambahkan: " + b4.getBookId() + " - \"" + b4.getTitle() + "\" by " + b4.getAuthor());

        Book b5 = new Book("Non-Fiction Life", "Mila", "Non-Fiction", 2018, 6);
        System.out.println("✓ Buku berhasil ditambahkan: " + b5.getBookId() + " - \"" + b5.getTitle() + "\" by " + b5.getAuthor());

        Book b6 = new Book("Tech World", "Tim", "Technology", 2025, 5);
        System.out.println("✓ Buku berhasil ditambahkan: " + b6.getBookId() + " - \"" + b6.getTitle() + "\" by " + b6.getAuthor());
        System.out.println();

        // ==== TRANSAKSI ====
        System.out.println("=== TRANSAKSI PEMINJAMAN ===");

        Transaction t1 = new Transaction(m1, b2, "01-12-2025", 14);
        System.out.println("✓ Peminjaman berhasil: " + m1.getName() + " meminjam \"" + b2.getTitle() + "\"");
        System.out.println("   Tanggal Pinjam: 01-12-2025 | Jatuh Tempo: " + t1.getDueDate());

        Transaction t2 = new Transaction(m2, b1, "05-12-2025", 14);
        System.out.println("✓ Peminjaman berhasil: " + m2.getName() + " meminjam \"" + b1.getTitle() + "\"");
        System.out.println("   Tanggal Pinjam: 05-12-2025 | Jatuh Tempo: " + t2.getDueDate());

        Transaction t3 = new Transaction(m3, b3, "10-11-2025", 14);
        System.out.println("✓ Peminjaman berhasil: " + m3.getName() + " meminjam \"" + b3.getTitle() + "\"");
        System.out.println("   Tanggal Pinjam: 10-11-2025 | Jatuh Tempo: " + t3.getDueDate());

        Transaction t4 = new Transaction(m4, b4, "20-11-2025", 14);
        System.out.println("✓ Peminjaman berhasil: " + m4.getName() + " meminjam \"" + b4.getTitle() + "\"");
        System.out.println("   Tanggal Pinjam: 20-11-2025 | Jatuh Tempo: " + t4.getDueDate());
        System.out.println();

        // ==== PENGEMBALIAN ====
        System.out.println("=== PENGEMBALIAN BUKU ===");

        t3.processReturn("04-12-2025");
        System.out.println("✓ " + m3.getName() + " mengembalikan \"" + b3.getTitle() + "\"");
        System.out.println("   Tanggal Kembali: 04-12-2025 | Terlambat: " + t3.getDaysLate() + " hari");
        System.out.println("   Denda: Rp " + (int) t3.getLateFee());

        t4.processReturn("03-12-2025");
        System.out.println("✓ " + m4.getName() + " mengembalikan \"" + b4.getTitle() + "\"");
        System.out.println("   Tanggal Kembali: 03-12-2025 | Tepat Waktu");
        System.out.println("   Denda: Rp 0");
        System.out.println();

        // ==== DAFTAR MEMBER ====
        System.out.println("============================================");
        System.out.println("DAFTAR ANGGOTA PERPUSTAKAAN");
        System.out.println("============================================");

        m1.displayInfo();
        System.out.println("--------------------------------------------");
        m2.displayInfo();
        System.out.println("--------------------------------------------");
        m3.displayInfo();
        System.out.println("--------------------------------------------");
        m4.displayInfo();

        System.out.println("============================================");
        System.out.println("Total Anggota Terdaftar: " + Member.getTotalMembers());
        System.out.println();

        // ==== DAFTAR BUKU ====
        System.out.println("============================================");
        System.out.println("DAFTAR KOLEKSI BUKU");
        System.out.println("============================================");

        b1.displayBookInfo();
        System.out.println("--------------------------------------------");
        b2.displayBookInfo();
        System.out.println("--------------------------------------------");
        b3.displayBookInfo();
        System.out.println("--------------------------------------------");
        b4.displayBookInfo();
        System.out.println("--------------------------------------------");
        b5.displayBookInfo();
        System.out.println("--------------------------------------------");
        b6.displayBookInfo();

        System.out.println("============================================");
        System.out.println("Total Buku Terdaftar: " + Book.getTotalBooks());
        System.out.println();

        // ==== TRANSAKSI ====
        System.out.println("============================================");
        System.out.println("DAFTAR TRANSAKSI PEMINJAMAN");
        System.out.println("============================================");

        t1.displayTransaction();
        System.out.println("--------------------------------------------");
        t2.displayTransaction();
        System.out.println("--------------------------------------------");
        t3.displayTransaction();
        System.out.println("--------------------------------------------");
        t4.displayTransaction();

        System.out.println("============================================");
        System.out.println("PROGRAM SELESAI");
        System.out.println("============================================");
    }
}
