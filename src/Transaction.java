import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private String transactionId;
    private Member member;
    private Book book;
    private String borrowDate;
    private String dueDate;
    private String returnDate;
    private int daysLate;
    private double lateFee;

    private static int totalTransactions = 0;
    public static final double LATE_FEE_PER_DAY = 2000.0;

    public Transaction(Member member, Book book, String borrowDate, int borrowDurationDays) {
        totalTransactions++;
        this.transactionId = String.format("TRX%03d", totalTransactions);
        this.member = member;
        this.book = book;
        this.borrowDate = borrowDate;

        LocalDate bd = LocalDate.parse(borrowDate, DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        LocalDate dd = bd.plusDays(borrowDurationDays);

        this.dueDate = dd.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        this.returnDate = null;
        this.daysLate = 0;
        this.lateFee = 0.0;

        book.borrowBook();
    }

    public void processReturn(String returnDate) {
        this.returnDate = returnDate;

        LocalDate rd = LocalDate.parse(returnDate, DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        LocalDate dd = LocalDate.parse(dueDate, DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        if (rd.isBefore(LocalDate.parse(borrowDate, DateTimeFormatter.ofPattern("dd-MM-yyyy")))) {
            throw new IllegalArgumentException("Tanggal kembali tidak valid!");
        }
        if (rd.isAfter(dd)) {
            daysLate = (int) (rd.toEpochDay() - dd.toEpochDay());
            calculateLateFee();
        }

        book.returnBook();
    }

    public void calculateLateFee() {
        double discount = member.getMembershipDiscount();
        lateFee = daysLate * LATE_FEE_PER_DAY * (1 - discount);
    }

    public void displayTransaction() {
        System.out.println("ID Transaksi: " + transactionId);
        System.out.println("Member: " + member.getName());
        System.out.println("Buku: " + book.getTitle());
        System.out.println("Pinjam: " + borrowDate);
        System.out.println("Jatuh Tempo: " + dueDate);
        System.out.println("Kembali: " + (returnDate == null ? "-" : returnDate));
        System.out.println("Status: " + getTransactionStatus());
        System.out.println("Denda: Rp " + lateFee);
        System.out.println();
    }

    public boolean isOverdue(String currentDate) {
        if (returnDate != null) return false;
        LocalDate cd = LocalDate.parse(currentDate, DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        LocalDate dd = LocalDate.parse(dueDate, DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        return  cd.isAfter(dd);
    }

    public String getTransactionStatus() {
        if (returnDate != null) return "Selesai";
        if (isOverdue("20-12-2025")) return "Terlambat";
        return "Aktif";
    }

    public static int getTotalTransactions() {
        return totalTransactions;
    }

    public String getDueDate() {
        return dueDate;
    }

    public int getDaysLate() {
        return daysLate;
    }

    public double getLateFee() {
        return lateFee;
    }
}
